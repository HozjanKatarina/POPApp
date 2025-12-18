package hr.foi.air.datastring

class DataStringyGent {
    companion object {
        fun from(dataClassStringified: String): Map<String, String> {
            val regex = Regex("""(\w+)=(\S+)(?:,|\))""")
            val matches = regex.findAll(dataClassStringified)
            val result = mutableMapOf<String, String>()
            for (match in matches) {
                val (key, value) = match.destructured
                result[key] = value
            }
            return result
        }
    }
}
