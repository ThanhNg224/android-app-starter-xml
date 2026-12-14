# UI contract

- Use semantic color roles and matching on-colors, not raw screen colors. Check 4.5:1 for ordinary text in both modes.
- Use resource strings for labels, statuses, errors and retry actions. Keep the English and Vietnamese keys in sync.
- Make actions reachable in a short viewport; use content height with a 48dp minimum instead of fixed height. Keep scroll and selection available with enlarged system fonts.
- Make each focusable control do something observable, expose its accessible label and role, and announce meaningful state changes politely.
- Keep existing content visible during a refresh. Expose loading, successful content, and an inline error with a way to recover. Avoid duplicate requests while a refresh is in flight.
- XML and the optional Compose bridge use the same color role resources. The bridge does not promise identical typography, component sizing or platform behavior.
