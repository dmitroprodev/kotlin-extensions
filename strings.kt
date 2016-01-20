package ext

/** "  hi  " -> "hi"; null -> "". */
fun String?.trimToEmpty(): String = this?.trim() ?: ""

/** Elide to max length with an ellipsis. */
fun String.elide(max: Int): String =
    if (length <= max) this
    else take(max - 1) + "…"

/** Safe blank check that does not NPE. */
val String?.isBlankSafe: Boolean
get() = this.isNullOrBlank()

/** Slugify: lower-case, non-alnum -> '-'. */
fun String.slug(): String =
    lowercased().replace(Regex("[^a-z0-9]+"), "-")
        .trim('-')

/** Capitalise first letter only. */
fun String.cap(): String =
    if (isEmpty()) this else this[0].uppercaseChar() + substring(1)
