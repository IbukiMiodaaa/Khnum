package net.hydra.jojomod.event.powers.khnum;

import java.text.Normalizer;
import java.util.Locale;
import java.util.Set;

/** Filters recognized identity-based slurs from messages sent while using Khnum. */
public final class KhnumChatBlacklist {
    private static final Set<String> BLOCKED_TERMS = Set.of(
            "nigger", "niggers", "nigga", "niggas", "niglet",
            "faggot", "faggots", "fag", "dyke", "tranny",
            "kike", "kikes", "chink", "chinks", "gook", "gooks",
            "spic", "spics", "wetback", "wetbacks", "beaner", "beaners",
            "coon", "coons", "raghead", "towelhead", "cracker"
    );

    private KhnumChatBlacklist() { }

    public static boolean containsSlur(String message) {
        if (message == null || message.isBlank()) return false;
        String normalized = Normalizer.normalize(message, Normalizer.Form.NFKD)
                .toLowerCase(Locale.ROOT)
                .replaceAll("\\p{M}+", "")
                .replaceAll("[^a-z0-9]", "");
        for (String blockedTerm : BLOCKED_TERMS) {
            if (normalized.contains(blockedTerm)) return true;
        }
        return false;
    }
}
