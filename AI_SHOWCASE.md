# Sky Relay | Why the next fan gets a different target

A booth queue changes players every few seconds. We wanted a fan to leave something playable for the next person. A score alone would give the next fan a number to beat. A timing error gives them a target to repair.

## An idea we rejected
Gemini proposed showing the previous miss as a pin and starting the next spark from it. That would misrepresent our model. The previous error changes when to hit the same star on the next turn. A separate recoil gauge also risked implying that the error passed to the very next star. Codex challenged both ideas and proposed separating the real nine-star progress from a looping example. In the second exchange Gemini favored that split and stressed a clear boundary. The example now shows one tap lighting one star. It never changes the shared sky. People can start immediately.

Codex assisted with implementation, translation, test generation, scripted browser input and caption preparation. Gemini supplied design critique from descriptions. Neither service runs in the game. The gate shift is deterministic.

## How IntelliJ IDEA changed the implementation
We used IntelliJ IDEA 2026.3.2, build IU-263.9005.84, through its official offline inspection and formatting commands. With WebChecks.xml, the initial web report had 19 entries across the game and a separate helper, 13 in the game. Inspection exposed browser code carrying Node exports and CSS selectors that the inspector could not associate with generated state. We removed the unused route generator and Node exports from the browser copy, kept the scoring function and represented cell state explicitly with data attributes and aria-current. An intermediate invalid background declaration was corrected. The subsequent release report had six entries, all in the helper.

That was an earlier build. We reran inspect.bat on the English game after adding the example. The final report has seven HTML findings, six presentational-tag warnings and a selector warning for waves, plus six in the development helper. We kept the current styling after checking the rendered screens. The footer counter exists and is hidden during the example. A report entry is a reason to check the UI, not a count of runtime failures.

The evidence folder contains project-relative reports from web-results, handoff-report, release-report and english-report in that order. To compare, put index.html and engine.js in src in a clean web module and run inspect.bat with the project directory, absolute WebChecks.xml path, an empty report directory and -v2. IDEA format.bat -allowDefaults formatted the Java checker. The Java project inspection could not resolve its SDK. We ran Java and browser tests separately from the command line. We did not verify GUI debugging or use Junie or Air.

## A check one millisecond apart
After a 150 ms early tap, an 84 ms late tap leaves 66 ms. At 85 ms late the remaining 65 ms is inside the lock window. Java and JavaScript agreed on all 272,483 signed combinations tested, covering incoming offsets from −260 to 260 and taps from −261 to 261. The untouched state is separate.

In the recorded Edge session, star one moved from 139 ms early to locked after a tap 153 ms late. That repair earned 53 personal points. Two scripted turns lit all nine stars. We repeated those inputs across ten skies in one offline tab with a virtual clock. The open question is whether a first-time visitor can explain why the target moved. We have no unbriefed visitor study.

[IDEA inspector](https://www.jetbrains.com/help/idea/command-line-code-inspector.html) · [IDEA formatter](https://www.jetbrains.com/help/idea/command-line-formatter.html)
