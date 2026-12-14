"""Guard semantic text colors and locale parity without Android tooling."""

from pathlib import Path
import unittest
import xml.etree.ElementTree as ET


ROOT = Path(__file__).resolve().parents[1]


def string_keys(path):
    return {
        (node.tag, node.attrib["name"])
        for node in ET.parse(path).getroot()
        if node.tag in ("string", "plurals", "string-array")
        and node.get("translatable") != "false"
    }


def luminance(argb):
    rgb = argb.lstrip("#")[-6:]
    channels = [int(rgb[i : i + 2], 16) / 255 for i in (0, 2, 4)]
    return sum(
        weight * (channel / 12.92 if channel <= 0.04045 else ((channel + 0.055) / 1.055) ** 2.4)
        for channel, weight in zip(channels, (0.2126, 0.7152, 0.0722))
    )


class UiContractTests(unittest.TestCase):
    def test_vietnamese_and_english_string_keys_match(self):
        for module in ("app", "core"):
            with self.subTest(module=module):
                resources = ROOT / module / "src/main/res"
                self.assertEqual(
                    string_keys(resources / "values/strings.xml"),
                    string_keys(resources / "values-vi/strings.xml"),
                )

    def test_semantic_color_pairs_support_ordinary_text(self):
        resources = ROOT / "core/src/main/res"
        roles = (
            "primary", "primary_container", "secondary", "secondary_container",
            "tertiary", "tertiary_container", "surface", "surface_variant",
            "background", "error", "error_container",
        )
        for mode in ("values", "values-night"):
            colors = {
                node.attrib["name"].removeprefix("core_color_"): luminance(node.text)
                for node in ET.parse(resources / mode / "colors.xml").getroot()
                if node.tag == "color"
            }
            for role in roles:
                with self.subTest(mode=mode, role=role):
                    dark, light = sorted((colors[role], colors[f"on_{role}"]))
                    self.assertGreaterEqual((light + 0.05) / (dark + 0.05), 4.5)


if __name__ == "__main__":
    unittest.main()
