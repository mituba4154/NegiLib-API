package org.mituba01.negilib.api

import org.bukkit.Bukkit
import java.util.Optional

/** Convenience lookup for [NegiLibService]. */
class NegiLib private constructor() {
    companion object {
        @JvmStatic
        fun service(): Optional<NegiLibService> {
            val registration = Bukkit.getServicesManager().getRegistration(NegiLibService::class.java)
            return Optional.ofNullable(registration?.provider)
        }

        /** Returns the service when its major version matches and its minor version is sufficient. */
        @JvmStatic
        fun service(requiredMajor: Int, requiredMinor: Int): Optional<NegiLibService> =
            service().filter { it.apiMajorVersion() == requiredMajor && it.apiMinorVersion() >= requiredMinor }
    }
}
