package ext

/** Pluck a key from a list of maps; missing -> skip. */
fun <T> List<Map<String, T>>.pluck(key: String): List<T> =
    filter { key in it }.map { it[key]!! }

/** Group by predicate result; nulls land in null bucket. */
fun <T, K> List<T>.groupByOrNull(key: (T) -> K?): Map<K?, List<T>> {
    val out = HashMap<K?, List<T>>()
    for (item in this) {
        val k = key(item)
        out.getOrPut(k) { ArrayList() }.add(item)
    }
    return out
}

/** First non-null from a list of results. */
fun <T> List<T?>.firstNonNullOr(default: () -> T): T =
    firstOrNull { it != null } ?: default()
