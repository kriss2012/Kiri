package com.kriss2012.kiri.about

import java.net.URLEncoder

/** External links for Kiri: repository, issues, and release update checks. */
object MikaLinks {
    const val REPO = "https://github.com/kriss2012/Kiri"
    const val REPO_LABEL = "github.com/kriss2012/Kiri"
    const val README = "$REPO#readme"
    const val RELEASES = "$REPO/releases"
    const val NEW_ISSUE = "$REPO/issues/new"
    /** Checks GitHub Releases API (unauthenticated). */
    const val LATEST_RELEASE_API = "https://api.github.com/repos/kriss2012/Kiri/releases/latest"

    /** Device and build details prefilled into the GitHub bug report template. */
    data class Device(
        val manufacturer: String,
        val model: String,
        val androidRelease: String,
        val sdk: Int,
        val versionName: String,
        val build: String,
    )

    /** Issue template .github/ISSUE_TEMPLATE/bug_report.yml. */
    const val BUG_TEMPLATE = "bug_report.yml"

    /** Prefilled fields matching .github/ISSUE_TEMPLATE/bug_report.yml field ids. */
    fun issueFields(d: Device): Map<String, String> {
        val model = if (d.model.startsWith(d.manufacturer, ignoreCase = true)) d.model else "${d.manufacturer} ${d.model}"
        return linkedMapOf(
            "kiri-version" to "${d.versionName} (${d.build})",
            "model" to model.trim(),
            "system" to "${d.androidRelease} (SDK ${d.sdk})",
        )
    }

    /** New issue URL with prefilled device/version query parameters. */
    fun issueUrl(d: Device): String =
        "$NEW_ISSUE?template=$BUG_TEMPLATE&" + issueFields(d).entries.joinToString("&") { (k, v) -> "$k=${encode(v)}" }

    private fun encode(s: String): String = URLEncoder.encode(s, "UTF-8").replace("+", "%20")
}
