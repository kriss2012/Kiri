<div align="center">

# ◈ K I R I ◈

### YOUR PHONE. YOUR AI. YOUR COMMAND.

**An AI assistant that works in the background — while you keep using your phone.**

<p>
  <a href="https://github.com/kriss2012/Kiri/releases/latest">
    <img src="https://img.shields.io/badge/⬇_DOWNLOAD_APK-ANDROID_10%2B-16a34a?style=for-the-badge" alt="Download APK">
  </a>
  <a href="https://github.com/kriss2012/Kiri">
    <img src="https://img.shields.io/github/stars/kriss2012/Kiri?style=for-the-badge&logo=github&label=STARS&color=f5b942" alt="GitHub stars">
  </a>
  <a href="https://github.com/kriss2012/Kiri/releases">
    <img src="https://img.shields.io/github/downloads/kriss2012/Kiri/total?style=for-the-badge&label=DOWNLOADS&color=0ea5e9" alt="Downloads">
  </a>
  <a href="https://github.com/kriss2012/Kiri/releases/latest">
    <img src="https://img.shields.io/github/v/release/kriss2012/Kiri?include_prereleases&style=for-the-badge&label=LATEST%20RELEASE" alt="Latest release">
  </a>
</p>

`OPEN SOURCE` &nbsp;·&nbsp; `FREE` &nbsp;·&nbsp; `NO ROOT` &nbsp;·&nbsp; `NO BACKEND SERVER`

[Get Started](#-get-started-in-three-steps) · [Features](#-capabilities) · [Architecture](#-how-it-works) · [Documentation](docs/README.en.md)

</div>

---

## ◈ The idea

Kiri turns everyday instructions into actions. Tell it what you need in one sentence: it can operate apps, browse websites, work with files, run code, generate media, handle phone calls, and interact with supported phone data.

It works through an isolated background display, so you can continue using your phone while tasks run.

> **Think it. Say it. Kiri gets to work.**

---

## ◈ A command center in your pocket

<table>
  <tr>
    <td width="50%" valign="top">

### ▣ App control
Operate apps through their interfaces. Ask about the screen you're viewing, navigate workflows, and complete tasks without manually switching between apps.

**Try:** `Bookmark the top three places on this screen.`

</td>
    <td width="50%" valign="top">

### ◉ Web intelligence
Use the built-in desktop-mode browser to research topics, compare products, read reviews, and download or upload files.

**Try:** `Compare these phones and make a table with sources.`

</td>
  </tr>
  <tr>
    <td width="50%" valign="top">

### ⌘ Files & computation
Work with documents and files in an isolated Linux environment. Use Python, Node, and shell tools to process information and create outputs.

**Try:** `Combine these receipts into one PDF.`

</td>
    <td width="50%" valign="top">

### ✦ Creative generation
Generate images and videos using supported model providers and your own API credentials.

**Try:** `Turn this photo into a five-second video.`

</td>
  </tr>
  <tr>
    <td width="50%" valign="top">

### ☎ Calls & communication
Answer incoming calls and place calls, then receive a summary and follow-up tasks. Voice features depend on device audio routing and configured providers.

**Try:** `Call the technician and ask what time works tomorrow.`

</td>
    <td width="50%" valign="top">

### ◷ Automation & mini-apps
Schedule recurring tasks, save workflows, and create interactive mini-tools with their own storage and scheduled hooks.

**Try:** `Check new GitHub issues every morning and rank the bugs.`

</td>
  </tr>
</table>

---

## ◈ Built for the way you use your phone

| Design principle | What it means |
|---|---|
| **Background-first** | Tasks run on a separate virtual display while you use your phone normally. |
| **App-flexible** | Reads app interfaces and interacts with them without requiring a dedicated adapter for every app. |
| **Simple setup** | One APK; no root access or constant PC connection required. |
| **Private by design** | No Kiri backend server. Requests go to the model provider you configure. |
| **Adaptable** | Can retain preferences and turn completed workflows into reusable skills. |

## ◈ What can you ask Kiri?

A few examples of natural-language tasks:

```text
"Summarize today's group chat."

"Find the pros and cons of these headphones from user reviews."

"Transcribe this voice memo into meeting notes."

"Check my app usage over the last seven days."

"Set alarms for 9:40 AM and 10:00 AM tomorrow."

"Create a daily summary of new issues in my GitHub repository."

"Combine these screenshots into an Excel spreadsheet."

"Turn on Do Not Disturb until 7 AM."
```

Kiri can also:
- Summon the assistant with a floating capsule or the configured default-assistant shortcut.
- Use the current screen as context through **Ask this screen**.
- Continue, redirect, or stop a running task.
- Save frequently used prompts and multi-step workflows.
- Support on-device speech recognition, cloud speech providers, and downloadable offline voice packs.
- Connect to MCP servers, plugins, and supported chat channels.

---

## ◈ How it works

Kiri coordinates your request, the selected model provider, and the Android helper. The helper opens apps in an isolated virtual display; Kiri uses interface information and screenshots when needed to decide what to do next.

```mermaid
flowchart TD
    A(["YOUR INSTRUCTION"]) --> B["Kiri Assistant"]
    B <--> C[("Chosen AI Model Provider")]
    B --> D["Task Planner"]
    D --> E["Android Phone Helper"]
    E --> F["Isolated Virtual Display"]
    F --> G["Installed Apps"]
    D --> H["Built-in Browser"]
    H --> I["Websites"]
    D --> J["Local Linux Sandbox"]
    J --> K["Python · Node · Shell"]
    D --> L["Phone Data & Calls"]
    L --> M["SMS · Calendar · Contacts · Voice"]
    style A fill:#102a43,stroke:#38bdf8,color:#fff
    style B fill:#172554,stroke:#60a5fa,color:#fff
    style C fill:#312e81,stroke:#a78bfa,color:#fff
    style F fill:#064e3b,stroke:#34d399,color:#fff
    style J fill:#3f2d16,stroke:#fbbf24,color:#fff
```

### Ways to summon Kiri

| Entry point | How it works |
|---|---|
| **Floating capsule** | Open Kiri over another app, ask about the current screen, or enter a task. |
| **Power button** | Set Kiri as the default digital assistant and use the long-press shortcut. |
| **Remote channels** | Send tasks through supported Telegram, Discord, Slack, or Feishu/WeChat integrations. |
| **Computer delegation** | Delegate phone tasks from supported coding agents or MCP clients. |

---

## ◈ Get started in three steps

### 01 — Install

Download the latest Android APK from the [GitHub Releases page](https://github.com/kriss2012/Kiri/releases/latest).

### 02 — Connect an AI model

Open **Settings → Models** and add an API key, or sign in with a supported option such as ChatGPT, xAI, or OpenRouter. Provider usage is billed by the provider; Kiri itself is free.

See [Models & sign-in](docs/models.en.md).

### 03 — Enable phone control

Follow **Settings → Phone control setup** to pair wireless debugging once.

See the [Setup guide](docs/setup-guide.en.md).

You can skip phone-control setup if you only need chat, web browsing, and local files.

<details>
<summary><strong>Install using a computer and a coding agent</strong></summary>

With your Android phone connected over USB, give your coding agent this instruction:

```text
Follow https://github.com/kriss2012/Kiri/blob/main/docs/install-with-agent.en.md
to install Kiri on the Android phone connected over USB.
```

</details>

---

## ◈ Compatibility

| Capability | Requirement |
|---|---|
| Chat, web browsing, and local files | Android 10 or higher |
| Phone app automation | Android 12 or higher |
| Recommended for phone automation | Android 14 or higher |
| Linux sandbox | `arm64-v8a` device |
| AI phone calls | Depends on device call-audio routing |

Not sure whether your device is compatible? Open **Settings → Advanced → Recovery & repair → Compatibility self-check** and share the result through a [device report](https://github.com/kriss2012/Kiri/issues/new?template=device-report.yml).

---

## ◈ Models & integrations

Kiri supports a broad range of model providers, including:

- **Hosted providers:** OpenAI, Anthropic, Gemini, xAI, Mistral, Groq, DeepSeek, Qwen, and others.
- **Routing and gateways:** OpenRouter and compatible API gateways.
- **Local model options:** Ollama and LM Studio.
- **Custom endpoints:** OpenAI-compatible, Anthropic, Gemini, or OpenAI Responses endpoints, where supported.

Provider availability and features may vary by configuration. See [Models & sign-in](docs/models.en.md).

### App and website guides

Kiri includes built-in guides for many popular apps and websites, including ChatGPT, Chrome, Discord, GitHub, Gmail, Google Calendar, Google Maps, Instagram, Netflix, Reddit, Slack, Spotify, Telegram, TikTok, Uber, WhatsApp, YouTube, and more.

The built-in guides help with common workflows; other apps and websites may still work through interface interaction.

---

## ◈ Privacy, permissions & safety

- **No Kiri backend server:** messages and screen context are sent to the model provider you configure.
- **On-device storage:** API keys and memories are encrypted on-device; chats and logs remain local.
- **User-controlled memory:** preferences and workflows can be retained when you choose to keep them. Passwords, verification codes, and card numbers are excluded from memory.
- **Action confirmation:** Ask mode confirms before spending money or taking irreversible actions.
- **Reviewable activity:** inspect task steps, taps, inputs, screenshots, and token usage.

Automating third-party apps or websites may be restricted by their terms of service. Review important actions and use the confirmation-based Ask mode.

Read the [Disclaimer](docs/disclaimer.en.md).

---

## ◈ Frequently asked questions

<details>
<summary><strong>Does Kiri need root access?</strong></summary>

No. Kiri does not require root access.

</details>

<details>
<summary><strong>Does Kiri need to stay connected to a computer?</strong></summary>

No constant PC tethering is required. Initial phone-control pairing uses wireless debugging.

</details>

<details>
<summary><strong>Why did wireless debugging turn off?</strong></summary>

Android may reset wireless debugging after a reboot or network change. If Kiri cannot re-enable it, pair again through Phone control setup.

</details>

<details>
<summary><strong>What if I cannot find Wireless debugging?</strong></summary>

Start the phone helper over USB from a computer. Follow the [Setup guide](docs/setup-guide.en.md).

</details>

<details>
<summary><strong>Can I use a model running on my computer?</strong></summary>

Yes. Choose a Custom provider and enter the model server's LAN URL, provided the phone can reach that address.

</details>

<details>
<summary><strong>Can Kiri operate every app?</strong></summary>

Kiri is designed to interact with app interfaces without a dedicated adapter for each app, but results depend on the app, Android version, permissions, and workflow. Login, CAPTCHA, and payment steps remain under your control.

</details>

---

## ◈ Explore the documentation

| Guide | Description |
|---|---|
| [User guide](docs/README.en.md) | Documentation index and reading order |
| [Features](docs/features.en.md) | Detailed feature reference |
| [Setup guide](docs/setup-guide.en.md) | Configure Android phone control |
| [Models & sign-in](docs/models.en.md) | Connect model providers |
| [Ask & Autonomous modes](docs/modes.en.md) | Understand task execution modes |
| [Computer integration](docs/computer.en.md) | Delegate tasks from a computer |
| [FAQ](docs/faq.en.md) | More troubleshooting and answers |
| [Architecture](docs/dev/architecture.md) | Technical architecture |

---

## ◈ Community & contributing

- **Report a bug:** [Open an issue](https://github.com/kriss2012/Kiri/issues/new/choose).
- **Send feedback:** Use **About → Send feedback** in the app to copy diagnostics.
- **Contribute:** Add app or website usage guides, or submit code pull requests. See [Contributing](.github/CONTRIBUTING.md).

<div align="center">

### BUILT TO MAKE YOUR PHONE MORE CAPABLE.

**If Kiri saves you time, give the repository a star.**

<a href="https://github.com/kriss2012/Kiri">
  <img src="https://img.shields.io/badge/⭐_STAR_KIRI_ON_GITHUB-Explore_the_project-f5b942?style=for-the-badge" alt="Star Kiri on GitHub">
</a>

<br><br>

[Apache-2.0 License](LICENSE) · [NOTICE](NOTICE) · [Third-party notices](licenses/THIRD_PARTY_NOTICES.md)

</div>
