# CreatorPulse AI

Personal Android app for creators: cross-platform insights, best upload time suggestion, and auto-reply engine (Instagram / Facebook / YouTube / Email).

**Package:** `com.creatorpulse.ai`  
**Personal use only** – paste your own API keys inside the app.

## Features
- Secure token vault (EncryptedSharedPreferences)
- Best upload time suggestion from platform patterns
- Background auto-reply engine (WorkManager + Foreground Service)
- LLM-powered natural replies (Gemini or OpenAI)

## How to get the APK
1. Go to the **Actions** tab of this repository
2. Open the latest successful **Build CreatorPulse AI APK** run
3. Download the artifact `CreatorPulse-AI-Debug-APK`

## First run
1. Open the app
2. Paste your Meta Graph token, YouTube key, Gmail app password, and Gemini/OpenAI key
3. Toggle Auto-Reply ON and tap Save & Start

## Notes
- Instagram / Facebook comment fetching requires a valid Business/Page access token and account IDs (currently stubs return empty until configured).
- YouTube replies need OAuth (API key alone is not enough for posting).
- Email IMAP/SMTP is stubbed for minimal size; can be expanded later.
