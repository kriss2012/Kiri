<div align="center">

<img src="docs/media/logo.png" alt="Kiri" width="88" />

# Kiri

**An AI assistant living on your phone: say one sentence, and it gets things done in the background.**

Operate apps, browse the web, run code, generate images and videos, answer and make phone calls, and read/write phone data. It works on an invisible background display while you keep using your phone normally.

<a href="https://github.com/kriss2012/Kiri/releases/latest"><img src="https://img.shields.io/badge/Download%20APK-Android%2010%2B-2ea043?style=for-the-badge&logo=android&logoColor=white" alt="Download APK" /></a> <a href="#get-started-in-three-steps"><img src="https://img.shields.io/badge/Get%20Started-↓-555?style=for-the-badge" alt="Get Started" /></a> <a href="docs/README.en.md"><img src="https://img.shields.io/badge/Docs-User%20Guide-555?style=for-the-badge" alt="Docs" /></a>

<a href="https://github.com/kriss2012/Kiri"><img src="https://img.shields.io/github/stars/kriss2012/Kiri?style=flat&logo=github&label=Star&color=FFD700" alt="Star" /></a> <a href="https://github.com/kriss2012/Kiri/releases"><img src="https://img.shields.io/github/downloads/kriss2012/Kiri/total?label=Downloads&color=2ea043" alt="Downloads" /></a> <a href="https://github.com/kriss2012/Kiri/releases/latest"><img src="https://img.shields.io/github/v/release/kriss2012/Kiri?include_prereleases&label=Release" alt="Release" /></a>

<sub>Open source & free · No backend server · No root required</sub>

<img src="docs/media/readme/hero.webp" width="100%" alt="Kiri demo animation showing Kiri operating apps in a background display, comparing products in a browser, charting expenses with Python, and handling calls" />

English · [简体中文](docs/readme/README.zh-CN.md) · [繁體中文](docs/readme/README.zh-Hant.md) · [日本語](docs/readme/README.ja.md) · [한국어](docs/readme/README.ko.md) · [Español](docs/readme/README.es.md) · [Türkçe](docs/readme/README.tr.md) · [Tiếng Việt](docs/readme/README.vi.md) · [Português](docs/readme/README.pt.md) · [Русский](docs/readme/README.ru.md) · [Bahasa Indonesia](docs/readme/README.id.md) · [العربية](docs/readme/README.ar.md) · [فارسی](docs/readme/README.fa.md)

</div>

<table>
<tr>
<td align="center" width="20%" valign="top">📱<br/><b>Never steals your screen</b><br/><sub>Works on a separate virtual display while you use your phone</sub></td>
<td align="center" width="20%" valign="top">🧩<br/><b>Works with any app</b><br/><sub>Reads screens and taps like a person, no per-app adapter needed</sub></td>
<td align="center" width="20%" valign="top">📲<br/><b>Ready out of the box</b><br/><sub>One APK, no root, no constant PC tethering</sub></td>
<td align="center" width="20%" valign="top">🔒<br/><b>Data stays on your phone</b><br/><sub>No Kiri server; sends only to the model provider you choose</sub></td>
<td align="center" width="20%" valign="top">🧠<br/><b>Gets smarter over time</b><br/><sub>Remembers preferences and turns completed tasks into skills</sub></td>
</tr>
</table>

## What it can do

Just say what you need. Everything below is captured from real device runs.

<table>
<tr>
<th colspan="2" align="center">📱 Operate any app</th>
<th align="center">🌐 Browse the web</th>
</tr>
<tr>
<td align="center" valign="top" width="33%"><img src="docs/media/readme/app-capsule-order.webp" width="220" alt="While watching a video, tap the capsule to order food; Kiri works inside the background display and pauses before payment for confirmation" /><br/><b>"Reorder from the same place as last time"</b><br/><sub>Tap the floating capsule without pausing your video; confirms before checkout</sub></td>
<td align="center" valign="top" width="33%"><img src="docs/media/readme/app-ask-screen-save.webp" width="220" alt="Using Ask This Screen on a list of places to bookmark the top three in another app" /><br/><b>"Bookmark the top three from this screen"</b><br/><sub>Uses "Ask this screen" and saves each spot in the background</sub></td>
<td align="center" valign="top" width="33%"><img src="docs/media/readme/web-compare-phones.webp" width="220" alt="Background desktop browser comparing specs and building a comparison table" /><br/><b>"Compare iPhone 17 Pro and Xiaomi 17 Pro in a table"</b><br/><sub>Browses reviews and specs in the background with cited sources</sub></td>
</tr>
<tr>
<th colspan="2" align="center">🧮 Files & computation</th>
<th align="center">🎨 Generate images & video</th>
</tr>
<tr>
<td align="center" valign="top"><img src="docs/media/readme/files-bill-chart.webp" width="220" alt="Sending a statement so Kiri runs Python to chart expenses" /><br/><b>"Chart where my money went last month"</b><br/><sub>Runs Python locally on your phone and replies with charts</sub></td>
<td align="center" valign="top"><img src="docs/media/readme/files-receipts-pdf.webp" width="220" alt="Picking receipt photos from the gallery and merging them into a PDF" /><br/><b>"Merge this month's receipt photos into a PDF"</b><br/><sub>Picks receipts directly from Photos and sends back a PDF</sub></td>
<td align="center" valign="top"><img src="docs/media/readme/gen-poster.webp" width="220" alt="Generating an event poster in PNG and A4 print-ready PDF" /><br/><b>"Make a poster for the weekend book club"</b><br/><sub>Generates artwork plus a print-ready A4 PDF</sub></td>
</tr>
<tr>
<th align="center">📞 Phone calls</th>
<th align="center">🗂️ Read & write phone data</th>
<th align="center">⏰ Automation</th>
</tr>
<tr>
<td align="center" valign="top"><img src="docs/media/readme/phone-auto-answer.webp" width="220" alt="AI call screening and outbound calling screen" /><br/><b>Answers incoming calls and places calls for you</b><br/><sub>Leaves a summary and follow-up tasks after hanging up</sub></td>
<td align="center" valign="top"><img src="docs/media/readme/data-app-usage.webp" width="220" alt="Checking screen-time usage rankings directly from Android usage stats" /><br/><b>"Which apps did I use most in the last 7 days?"</b><br/><sub>Reads device stats directly in seconds</sub></td>
<td align="center" valign="top"><img src="docs/media/readme/auto-daily-issues.webp" width="220" alt="Scheduling a daily 8 AM summary of newly opened GitHub issues for kriss2012/Kiri" /><br/><b>"Check new issues at 8 AM daily and rank bugs"</b><br/><sub>Sets a recurring schedule and runs automatically</sub></td>
</tr>
</table>

You can also ask Kiri to:

- **Operate apps**: "Summarize today's group chat"; set Kiri as the default digital assistant to summon it with the current screen via long-press power button <sub>(Works across apps without root; login, CAPTCHAs, and payments always stay with you)</sub>
- **Browse the web**: "Summarize pros and cons of these headphones from user reviews", "Download this paper PDF and translate the abstract" <sub>(Built-in desktop-mode browser with persistent logins, downloads, and uploads)</sub>
- **Files**: "Transcribe this voice memo into meeting notes", "Combine these screenshots into an Excel spreadsheet" <sub>(Isolated Linux sandbox per conversation with Python, Node, and shell)</sub>
- **Media generation**: Send a photo and ask "Change the background to a beach" or "Turn this photo into a 5-second video" <sub>(Uses your own OpenAI, Gemini, or Seedance keys)</sub>
- **Calls**: "Call the technician and ask what time tomorrow works", then draft a follow-up message after hanging up <sub>(Standard ASR -> LLM -> TTS pipeline with any model, plus Realtime voice support)</sub>
- **Phone data**: "Text everyone about moving tomorrow's meeting to 4 PM", "What was that OTP code?", "Turn on Do Not Disturb until 7 AM" <sub>(Confirms before deleting or sending messages)</sub>
- **Automation**: "Check daily deals and alert me when the price drops by more than \$10"
- **Mini-apps**: "Build me a water-intake tracker", "How much water did I drink this week?" <sub>(Interactive mini-tools built right in chat, with their own storage and scheduled hooks)</sub>

## Summon it anywhere

<table>
<tr>
<td align="center" width="26%"><img src="docs/media/readme/remote-wechat.webp" width="180" alt="Remotely messaging Kiri via chat channels to check kriss2012/Kiri GitHub stats and send back a screenshot" /><br/><b>Message it on the go</b><br/><sub>Send tasks from Telegram, Discord, Slack, or Feishu/WeChat</sub></td>
<td align="center" width="74%"><img src="docs/media/readme/remote-computer.webp" width="700" alt="Sending a task from a computer CLI or MCP client to Kiri running on a phone" /><br/><b>Dispatch tasks from your computer</b><br/><sub>Let Claude Code or Codex delegate phone tasks (<a href="docs/computer.en.md">Use Kiri from a computer</a>)</sub></td>
</tr>
</table>

| Entry point | How it works |
|---|---|
| **Floating capsule** | Tap the capsule over any app and choose "Ask this screen" to ask about what is currently visible, or type/speak directly |
| **Power button** | When set as the default digital assistant, long-press to bring up Kiri with the current screen attached |
| **Phone calls** | Answer calls or dial out on your behalf, then deliver a summary and follow-up actions |

## Get started in three steps

1. **Install**: Download the APK from [Releases](https://github.com/kriss2012/Kiri/releases/latest).
2. **Connect a model**: Open Settings › Models to enter an API key, or sign in with ChatGPT, xAI, or OpenRouter ([Models & sign-in](docs/models.en.md)). Usage is billed only by your chosen provider; Kiri itself is free.
3. **Enable phone control**: Follow Settings › Phone control setup to pair wireless debugging once ([Setup guide](docs/setup-guide.en.md)). You can skip this step if you only need chat, web browsing, and local files.

Then try asking: "Set alarms for 9:40 AM and 10:00 AM tomorrow."

> 💡 Have a computer nearby? Send this prompt to your coding agent to install Kiri over USB:<br/>
> `Follow https://github.com/kriss2012/Kiri/blob/main/docs/install-with-agent.en.md to install Kiri on the Android phone connected over USB.`

## And more

<table>
<tr>
<td align="center" width="25%"><img src="docs/media/readme/skip-splash-ad.webp" width="150" alt="Automatic splash ad skipping" /><br/><sub>Skips splash ads automatically</sub></td>
<td align="center" width="25%"><img src="docs/media/readme/ask-screen-reply.webp" width="150" alt="Asking Kiri how to reply to a message on screen" /><br/><sub>Ask this screen: "How should I reply?"</sub></td>
<td align="center" width="25%"><img src="docs/media/readme/teach-skill.webp" width="150" alt="Teaching Kiri a workflow once to save as a skill" /><br/><sub>Demonstrate once, save as a skill</sub></td>
<td align="center" width="25%"><img src="docs/media/readme/memory-preference.webp" width="150" alt="Remembering user preferences across conversations" /><br/><sub>Tell it once, remembered next time</sub></td>
</tr>
</table>

- **Steer mid-task**: Add details, correct course, or stop anytime while running; say "continue" to resume from where it paused.
- **Quick tasks & workflows**: Save frequent prompts with fill-in blanks or chain multi-step workflows together.
- **Hold to talk**: Supports on-device recognition, cloud speech providers, or offline downloadable voice packs.
- **Extensions**: Built-in MCP support (Notion, GitHub, and custom servers), plugins, and chat bots ([Feishu](docs/feishu.en.md)).
- **Inspectable steps**: Review every tap, input, screenshot, and daily/per-provider token usage.

Default mode is **Ask** (confirms before spending money or taking irreversible actions), or switch to **Autonomous** ([Ask and Autonomous](docs/modes.en.md)). See [Features in detail](docs/features.en.md) for everything Kiri supports.

<details>
<summary>Apps and websites with built-in guides (others still work too)</summary>

<!-- generated:knowledge:start -->
<!-- Generated by ./gradlew updateReadme; do not edit by hand -->
| Category | Built in |
|---|---|
| **Apps** | 阿里巴巴, 支付宝, Amazon, Android 设置, 百度, 百家号, 哔哩哔哩, BOSS直聘, ChatGPT, Chrome, 得到, 大众点评, Discord, 抖音, 飞书, GitHub, Gmail, Google Calendar, Google Maps, Instagram, 京东, 即刻, 快手, 领英, 美团, 美团外卖, Netflix, 拼多多, QQ, QQ邮箱, QQ音乐, Reddit, Slack, Spotify, 淘宝, Telegram, TikTok, 今日头条, Uber, Uber Eats, 微信, 微博, WhatsApp, X, 闲鱼, 小黑盒, 小红书, YouTube, 知乎 |
| **Websites** | 铁路12306, 1688, Amazon, 百度搜索, 哔哩哔哩, Google Calendar, 携程旅行, 大众点评, 豆瓣, 抖音, GitHub, Instagram, 京东, Gmail, Google Maps, 美团, 淘宝网, Telegram, 百度贴吧, 百度热搜, 微博, 搜狗微信, WhatsApp, 小红书, 小宇宙, QQ音乐, YouTube, 知乎, BOSS直聘 |
| **How-to skills** | App 自带函数, 改 Mika 自己的设置, 把内容整理成文字, 处理 PDF 文档, 查清一件事, 消息与邮件, 做小应用, 写技能 |
<!-- generated:knowledge:end -->

</details>

<details>
<summary>Supported model providers</summary>

<!-- generated:providers:start -->
<!-- Generated by ./gradlew updateReadme; do not edit by hand -->
Presets for DeepSeek, Qwen, Alibaba Bailian Token Plan, Kimi, Zhipu, Zhipu Coding Plan, SiliconFlow, Volcengine Ark, Volcengine Ark Coding Plan, Volcengine Ark Agent Plan, MiniMax, StepFun, Tencent Hunyuan, Baidu Qianfan, OpenRouter, OpenDesign Go, OpenCode Go, Anthropic, Gemini, OpenAI, xAI, Mistral, Groq, Cloudflare Workers AI, Ollama, LM Studio and more; for any other provider pick Custom (Custom), which takes any OpenAI-compatible, Anthropic, Gemini or OpenAI Responses endpoint.
<!-- generated:providers:end -->

</details>

## Supported devices

Android 10+ supports chat, web browsing, and local files; operating phone apps requires Android 12+, with **Android 14+ recommended**. Not sure if your device works? Run Settings › Advanced › Recovery & repair › **Compatibility self-check**, and share results via a [device report](https://github.com/kriss2012/Kiri/issues/new?template=device-report.yml).

<details>
<summary>Detailed requirements</summary>

| | Requirement |
|---|---|
| Chat, web, files | Android 10 or higher |
| Phone app automation | Android 12 or higher; **Android 14+ recommended** (independent display focus and concurrent background runs) |
| Linux sandbox | `arm64-v8a` device |
| AI phone calls | Depends on device call-audio routing |

</details>

## Privacy & security

- **No Kiri server**: Your messages and screen context are sent only to the model providers you configure. API keys and memories are encrypted on-device, chats and logs remain local, and update checks query only GitHub and any configured update mirrors (which you can customize or turn off).
- Memory saves only preferences and workflows you choose to keep; passwords, verification codes, and card numbers are excluded.
- Automating third-party apps or websites may violate their terms of service; use Ask mode and review important actions ([Disclaimer](docs/disclaimer.en.md)).

<details>
<summary><b>FAQ</b></summary>

**Wireless debugging turned off by itself?** Android resets wireless debugging on reboot or network change. When permitted, Kiri re-enables it automatically; otherwise re-pair in Phone control setup.

**Cannot find Wireless debugging in Developer options?** Start the phone helper over USB from a computer instead ([Setup guide](docs/setup-guide.en.md)).

**Can I use local models running on my computer?** Yes—choose Custom provider and enter your LAN URL.

More answers in the [FAQ](docs/faq.en.md).

</details>

## How it works

The phone helper launches via wireless debugging (paired once) and opens apps inside an isolated virtual display; Kiri reads the UI tree and checks screenshots when needed to decide the next action. See [Architecture](docs/dev/architecture.md) for full details.

<details>
<summary>Architecture diagram</summary>

```mermaid
flowchart LR
    you["Your prompt"] --> kiri["Kiri<br/>(on your phone)"]
    kiri <--> model["Chosen model provider"]
    kiri --> screen["Background display<br/>Phone helper + Accessibility"] --> apps["Phone apps"]
    kiri --> web["Built-in browser"] --> sites["Websites"]
    kiri --> data["Phone data<br/>SMS, Calendar, Contacts…"]
    kiri --> box["Linux sandbox"]
    kiri --> call["Phone calls<br/>Voice & Realtime"]
```

</details>

## Community & contributing

- **Docs**: Full index and reading order in [Documentation](docs/README.en.md)
- **Report issues**: [Open an issue](https://github.com/kriss2012/Kiri/issues/new/choose); use About › Send feedback in the app to copy diagnostics
- **Contribute**: Add usage guides for an app or website (plain Markdown, no coding required) or submit code PRs—see [Contributing](.github/CONTRIBUTING.md)

<p align="center">⭐ If Kiri saves you time, consider starring the repository.</p>

## Star History

<a href="https://star-history.com/#kriss2012/Kiri&Date">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/svg?repos=kriss2012/Kiri&type=Date&theme=dark" />
    <img alt="Star History Chart" src="https://api.star-history.com/svg?repos=kriss2012/Kiri&type=Date" width="600" />
  </picture>
</a>

## Contributors

Thanks to everyone who contributes to Kiri:

<a href="https://github.com/kriss2012/Kiri/graphs/contributors">
  <img src="https://contrib.rocks/image?repo=kriss2012/Kiri&max=100&columns=12" alt="Contributors" />
</a>

## License

[Apache-2.0](LICENSE) · [NOTICE](NOTICE) · [Third-party notices](licenses/THIRD_PARTY_NOTICES.md)
