# UI contract

- Use semantic color roles and matching on-colors, not raw screen colors. Check 4.5:1 for ordinary text in both modes.
- Use resource strings for labels, statuses, errors and retry actions. Keep the English and Vietnamese keys in sync.
- Make actions reachable in a short viewport; use content height with a 48dp minimum instead of fixed height. Keep scroll and selection available with enlarged system fonts.
- Make each focusable control do something observable, expose its accessible label and role, and announce meaningful state changes politely.
- Keep existing content visible during a refresh. Expose loading, successful content, and an inline error with a way to recover. Avoid duplicate requests while a refresh is in flight.
- XML and the optional Compose bridge use the same color role resources. The bridge does not promise identical typography, component sizing or platform behavior.

## Verification

- `python3 -B -m unittest discover -s scripts -p 'test_ui_contract.py' -v`: English/Vietnamese keys and contrast in both themes.
- `./gradlew :app:testDebugUnitTest`: counter readiness, duplicate weather refresh, and preserving the last result on failure.
- `./gradlew :app:connectedDebugAndroidTest`: navigation, Settings language recreation, the UI Kit action, and reachability of the Demo counter. The CI UI contract job repeats the scroll test at 320dp and 200% system font size.
- Review landscape, tablet layouts, TalkBack traversal, and copy in both locales on an emulator or device; automated checks don't replace that pass.
