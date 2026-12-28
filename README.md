# Sky Relay
A 20-second timing game for the Cloud9 event booth. Fans take turns lighting one nine-star constellation. The next fan can repair a near miss even if the previous fan has left.

## Run and test
Open index.html in a recent desktop browser with JavaScript enabled. For offline play download the repository, extract it and open the file directly in Edge. For hosting, serve index.html as a static page. The SVG graphics, styles and game code are inline. No build, account, network, music, external assets or game data are needed.

1. Start with Space, a click or a tap on the sky. The example loops separately from the nine real stars. Press once per star when the gold spark reaches the mint ring. Each of the nine windows lasts 2.2 seconds.
2. Look for mint locks and pink near misses. A first tap 139 ms early leaves a pink star. On the next turn aim 139 ms late on that star to cancel the error. An already locked star stays lit, but still offers personal points. Attempts that would make an inherited error worse leave it unchanged.
3. Compare your score out of 900 with the team count. Personal timing is measured from the original beat. A team repair can cost personal points. The results show how many milliseconds this turn cleared.
4. Continue immediately or wait for the handoff at 3.5 seconds and idle mode at five. Each turn resets the personal score. Starting after 9/9 creates a fresh sky.

## Operator notes
Keep one foreground tab on the same station. Hiding the page during play cancels that turn. Reloading clears the shared sky and the in-memory CSV buffer. The daily top five use local storage if available. Local CSV saves up to 100 completed turns without names. No second display or cloud leaderboard is required. Use a fresh browser profile for a clean test.

## Optional developer checks
With JDK 21 run `java Resonance.java` and `java Resonance.java demo.csv`. The latter verifies the 18 exported attempts from the filmed demo, totaling 1,147 points and 1,031 ms of repair. A value of 999 marks an untouched star in the phase columns or a timeout in the input column. The standalone browser game does not load engine.js, an earlier development helper retained for inspection reproducibility.

With Node, Python 3 and JDK 21 available on PATH, run `python parity.py` to compare the independent Java model against the inline phase function. For the optional 20-turn test, install Playwright in a separate development environment with Edge available, set PW_PATH to the absolute Playwright package directory and run `node stress.cjs`. See [the development story](AI_SHOWCASE.md) for the inspection profile, tradeoffs and scope of testing.
