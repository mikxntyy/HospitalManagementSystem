# Test report

Environment: JDK 21. Two kinds of checks were made:

- `ScenarioTest`: 35 of 35 checks passed, see [scenario-test-output.txt](scenario-test-output.txt)
- a menu session in `Main`, see [menu-session-output.txt](menu-session-output.txt) (typed values are not shown in the file, they are listed below in the same order)

## Object checks (`ScenarioTest`)

| Scenario | Input | Expected | Actual |
|---|---|---|---|
| Create patients and doctors | Two of each, created in turn | Unique IDs across both subclasses | IDs 1, 2, 3, 4 |
| Invalid constructor input | Blank or null text, age -1 and 121, balance `NaN`, salary -500 | Safe defaults | `Unknown`, `0`, `Not assigned`, `0.0` |
| Invalid setter input | Null name, age 121, infinite salary, blank specialization | Existing values unchanged | All setters returned `false`, values unchanged |
| Nonfinite amounts | `NaN`, `Infinity`, charge that overflows the balance | Rejected, balance unchanged | All rejected, balance `4000.0` |
| Department limits | Same doctor twice, doctor over capacity | Rejected | Both returned `false` |

## Menu session (`Main`)

| Scenario | Typed values | Expected | Actual |
|---|---|---|---|
| Charge 2000 to balance 5000 | `6`, `1`, `2000` | Balance 7000 | `[OK] Charge added.` Balance 7000.00 |
| Pay 3000 from balance 7000 | `7`, `1`, `3000` | Balance 4000 | `[OK] Payment accepted.` Balance 4000.00 |
| Pay 5000 from balance 4000 | `7`, `1`, `5000` | Rejected, balance unchanged | `[ERROR] Rejected`, balance 4000.00 |
| Zero, negative, nonfinite, text | `6`, `1`, then `0` / `-20` / `Infinity` / `ten` | Rejected, balance unchanged | `[ERROR] Rejected` four times, balance 4000.00 |
| Unknown ID | `5`, `77` | Error, menu continues | `[ERROR] No person with this ID.` |
| Existing ID | `5`, `5` | Doctor 5 displayed | Irina Volkova displayed |
| Doctor's ID in a payment | `7`, `4` | Error, menu continues | `[ERROR] No patient with this ID.` |
| Invalid menu input | `menu`, `12`, empty line | Error, menu continues | `[ERROR] There is no such option.` three times |
| Update a specialization | `8`, `4`, `Sports Medicine` | Appointment shows the new value | Option 4 shows `Sports Medicine` for Yerlan Tulegenov |
| Blank specialization | `8`, `4`, empty line | Rejected | `[ERROR] Specialization must not be blank.` |
| Display lists, departments, appointments | `1`, `2`, `3`, `4` | Correct linked objects and details | Matches the objects created in `Main` |
| Exit | `0` | Normal termination | `The program is closed.`, exit code 0 |
