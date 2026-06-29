# Google Play Families Program — Class 1 English

## Designed for Families

Class 1 English is designed for children ages **5–7** (NCERT Class 1, India) and targets the [Google Play Designed for Families](https://support.google.com/googleplay/android-developer/answer/9893335) program.

### Age-appropriate content

- All learning content (alphabet, phonics, sight words, simple sentences) is curated in-app with bilingual English/Hindi support and no user-generated content.
- FLASHCARD, SPELL, READ, and QUIZ modes contain **no third-party advertising** during active play.

### COPPA compliance

- No personal information is collected from children without verifiable parental consent.
- Analytics and ads are gated behind the consent/onboarding flow in the app shell.
- Learning screens (`GameScreen` / `Class5EnglishBoard`) do **not** display ads during active play.

### Advertising policy

- `AdBanner` may remain in the app shell (home, settings, post-level dialogs) for monetization of non-learning surfaces.
- **Recommendation:** Implement a **parent gate** (math problem or hold-to-unlock) before showing any interstitial or rewarded ad, especially when navigating away from learning content.
- Do not show ads on FLASHCARD / SPELL / READ / QUIZ screens.

### Privacy

- See [PRIVACY_POLICY.md](PRIVACY_POLICY.md) for data handling details.
- Replace the stub `google-services.json` with your Firebase project before release.

### Store listing

- Set **Target audience** to ages 6–8 (or 5 and under if listing for younger siblings) in Play Console.
- Enable **Designed for Families** and complete the Families Policy questionnaire.
- Declare ads and COPPA status accurately.
