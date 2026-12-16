package sun.util.locale;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class LocaleMatcher {
    public static List<Locale> filter(List<Locale.LanguageRange> priorityList, Collection<Locale> locales, Locale.FilteringMode mode) {
        if (priorityList.isEmpty() || locales.isEmpty()) {
            return new ArrayList();
        }
        List<String> tags = new ArrayList<>();
        for (Locale locale : locales) {
            tags.add(locale.toLanguageTag());
        }
        List<String> filteredTags = filterTags(priorityList, tags, mode);
        List<Locale> filteredLocales = new ArrayList<>(filteredTags.size());
        for (String tag : filteredTags) {
            filteredLocales.add(Locale.forLanguageTag(tag));
        }
        return filteredLocales;
    }

    public static List<String> filterTags(List<Locale.LanguageRange> priorityList, Collection<String> tags, Locale.FilteringMode mode) {
        String range;
        if (priorityList.isEmpty() || tags.isEmpty()) {
            return new ArrayList();
        }
        if (mode == Locale.FilteringMode.EXTENDED_FILTERING) {
            return filterExtended(priorityList, tags);
        }
        ArrayList<Locale.LanguageRange> list = new ArrayList<>();
        for (Locale.LanguageRange lr : priorityList) {
            String range2 = lr.getRange();
            if (range2.startsWith("*-") || range2.indexOf("-*") != -1) {
                if (mode == Locale.FilteringMode.AUTOSELECT_FILTERING) {
                    return filterExtended(priorityList, tags);
                }
                if (mode == Locale.FilteringMode.MAP_EXTENDED_RANGES) {
                    if (range2.charAt(0) == '*') {
                        range = "*";
                    } else {
                        range = range2.replaceAll("-[*]", String.EMPTY);
                    }
                    list.add(new Locale.LanguageRange(range, lr.getWeight()));
                } else if (mode == Locale.FilteringMode.REJECT_EXTENDED_RANGES) {
                    throw new IllegalArgumentException("An extended range \"" + range2 + "\" found in REJECT_EXTENDED_RANGES mode.");
                }
            } else {
                list.add(lr);
            }
        }
        return filterBasic(list, tags);
    }

    private static List<String> filterBasic(List<Locale.LanguageRange> priorityList, Collection<String> tags) {
        List<Locale.LanguageRange> nonZeroRanges;
        List<Locale.LanguageRange> zeroRanges;
        int len;
        int splitIndex = splitRanges(priorityList);
        if (splitIndex != -1) {
            nonZeroRanges = priorityList.subList(0, splitIndex);
            zeroRanges = priorityList.subList(splitIndex, priorityList.size());
        } else {
            nonZeroRanges = priorityList;
            zeroRanges = List.of();
        }
        List<String> list = new ArrayList<>();
        for (Locale.LanguageRange lr : nonZeroRanges) {
            String range = lr.getRange();
            if (range.equals("*")) {
                return new ArrayList(removeTagsMatchingBasicZeroRange(zeroRanges, tags));
            }
            for (String tag : tags) {
                String lowerCaseTag = tag.toLowerCase(Locale.ROOT);
                if (lowerCaseTag.startsWith(range) && (lowerCaseTag.length() == (len = range.length()) || lowerCaseTag.charAt(len) == '-')) {
                    if (!caseInsensitiveMatch(list, lowerCaseTag) && !shouldIgnoreFilterBasicMatch(zeroRanges, lowerCaseTag)) {
                        list.add(tag);
                    }
                }
            }
        }
        return list;
    }

    private static Collection<String> removeTagsMatchingBasicZeroRange(List<Locale.LanguageRange> zeroRange, Collection<String> tags) {
        if (zeroRange.isEmpty()) {
            return removeDuplicates(tags);
        }
        List<String> matchingTags = new ArrayList<>();
        for (String tag : tags) {
            String lowerCaseTag = tag.toLowerCase(Locale.ROOT);
            if (!shouldIgnoreFilterBasicMatch(zeroRange, lowerCaseTag) && !caseInsensitiveMatch(matchingTags, lowerCaseTag)) {
                matchingTags.add(tag);
            }
        }
        return matchingTags;
    }

    private static Collection<String> removeDuplicates(Collection<String> tags) {
        final Set<String> distinctTags = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        return tags.stream().filter(new Predicate() { // from class: sun.util.locale.LocaleMatcher$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean add;
                add = Set.this.add((String) obj);
                return add;
            }
        }).toList();
    }

    private static boolean caseInsensitiveMatch(List<String> list, final String tag) {
        return list.stream().anyMatch(new Predicate() { // from class: sun.util.locale.LocaleMatcher$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean equalsIgnoreCase;
                equalsIgnoreCase = ((String) obj).equalsIgnoreCase(String.this);
                return equalsIgnoreCase;
            }
        });
    }

    private static boolean shouldIgnoreFilterBasicMatch(List<Locale.LanguageRange> zeroRange, String tag) {
        int len;
        if (zeroRange.isEmpty()) {
            return false;
        }
        for (Locale.LanguageRange lr : zeroRange) {
            String range = lr.getRange();
            if (range.equals("*")) {
                return true;
            }
            if (tag.startsWith(range) && (tag.length() == (len = range.length()) || tag.charAt(len) == '-')) {
                return true;
            }
        }
        return false;
    }

    private static List<String> filterExtended(List<Locale.LanguageRange> priorityList, Collection<String> tags) {
        List<Locale.LanguageRange> nonZeroRanges;
        List<Locale.LanguageRange> zeroRanges;
        int splitIndex = splitRanges(priorityList);
        if (splitIndex != -1) {
            nonZeroRanges = priorityList.subList(0, splitIndex);
            zeroRanges = priorityList.subList(splitIndex, priorityList.size());
        } else {
            nonZeroRanges = priorityList;
            zeroRanges = List.of();
        }
        List<String> list = new ArrayList<>();
        for (Locale.LanguageRange lr : nonZeroRanges) {
            String range = lr.getRange();
            if (range.equals("*")) {
                return new ArrayList(removeTagsMatchingExtendedZeroRange(zeroRanges, tags));
            }
            String[] rangeSubtags = range.split(LanguageTag.SEP);
            for (String tag : tags) {
                String lowerCaseTag = tag.toLowerCase(Locale.ROOT);
                String[] tagSubtags = lowerCaseTag.split(LanguageTag.SEP);
                int splitIndex2 = splitIndex;
                List<Locale.LanguageRange> nonZeroRanges2 = nonZeroRanges;
                if (rangeSubtags[0].equals(tagSubtags[0]) || rangeSubtags[0].equals("*")) {
                    int rangeIndex = matchFilterExtendedSubtags(rangeSubtags, tagSubtags);
                    if (rangeSubtags.length == rangeIndex && !caseInsensitiveMatch(list, lowerCaseTag) && !shouldIgnoreFilterExtendedMatch(zeroRanges, lowerCaseTag)) {
                        list.add(tag);
                    }
                    splitIndex = splitIndex2;
                    nonZeroRanges = nonZeroRanges2;
                } else {
                    splitIndex = splitIndex2;
                    nonZeroRanges = nonZeroRanges2;
                }
            }
        }
        return list;
    }

    private static Collection<String> removeTagsMatchingExtendedZeroRange(List<Locale.LanguageRange> zeroRange, Collection<String> tags) {
        if (zeroRange.isEmpty()) {
            return removeDuplicates(tags);
        }
        List<String> matchingTags = new ArrayList<>();
        for (String tag : tags) {
            String lowerCaseTag = tag.toLowerCase(Locale.ROOT);
            if (!shouldIgnoreFilterExtendedMatch(zeroRange, lowerCaseTag) && !caseInsensitiveMatch(matchingTags, lowerCaseTag)) {
                matchingTags.add(tag);
            }
        }
        return matchingTags;
    }

    private static boolean shouldIgnoreFilterExtendedMatch(List<Locale.LanguageRange> zeroRange, String tag) {
        if (zeroRange.isEmpty()) {
            return false;
        }
        String[] tagSubtags = tag.split(LanguageTag.SEP);
        for (Locale.LanguageRange lr : zeroRange) {
            String range = lr.getRange();
            if (range.equals("*")) {
                return true;
            }
            String[] rangeSubtags = range.split(LanguageTag.SEP);
            if (rangeSubtags[0].equals(tagSubtags[0]) || rangeSubtags[0].equals("*")) {
                int rangeIndex = matchFilterExtendedSubtags(rangeSubtags, tagSubtags);
                if (rangeSubtags.length == rangeIndex) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int matchFilterExtendedSubtags(String[] rangeSubtags, String[] tagSubtags) {
        int rangeIndex = 1;
        int tagIndex = 1;
        while (rangeIndex < rangeSubtags.length && tagIndex < tagSubtags.length) {
            if (rangeSubtags[rangeIndex].equals("*")) {
                rangeIndex++;
            } else if (rangeSubtags[rangeIndex].equals(tagSubtags[tagIndex])) {
                rangeIndex++;
                tagIndex++;
            } else {
                if (tagSubtags[tagIndex].length() == 1 && !tagSubtags[tagIndex].equals("*")) {
                    break;
                }
                tagIndex++;
            }
        }
        return rangeIndex;
    }

    public static Locale lookup(List<Locale.LanguageRange> priorityList, Collection<Locale> locales) {
        if (priorityList.isEmpty() || locales.isEmpty()) {
            return null;
        }
        List<String> tags = new ArrayList<>();
        for (Locale locale : locales) {
            tags.add(locale.toLanguageTag());
        }
        String lookedUpTag = lookupTag(priorityList, tags);
        if (lookedUpTag == null) {
            return null;
        }
        return Locale.forLanguageTag(lookedUpTag);
    }

    public static String lookupTag(List<Locale.LanguageRange> priorityList, Collection<String> tags) {
        List<Locale.LanguageRange> nonZeroRanges;
        List<Locale.LanguageRange> zeroRanges;
        if (priorityList.isEmpty() || tags.isEmpty()) {
            return null;
        }
        int splitIndex = splitRanges(priorityList);
        if (splitIndex != -1) {
            nonZeroRanges = priorityList.subList(0, splitIndex);
            zeroRanges = priorityList.subList(splitIndex, priorityList.size());
        } else {
            nonZeroRanges = priorityList;
            zeroRanges = List.of();
        }
        for (Locale.LanguageRange lr : nonZeroRanges) {
            String range = lr.getRange();
            if (!range.equals("*")) {
                for (String rangeForRegex = range.replace("*", "\\p{Alnum}*"); !rangeForRegex.isEmpty(); rangeForRegex = truncateRange(rangeForRegex)) {
                    for (String tag : tags) {
                        String lowerCaseTag = tag.toLowerCase(Locale.ROOT);
                        if (lowerCaseTag.matches(rangeForRegex) && !shouldIgnoreLookupMatch(zeroRanges, lowerCaseTag)) {
                            return tag;
                        }
                    }
                }
            }
        }
        return null;
    }

    private static boolean shouldIgnoreLookupMatch(List<Locale.LanguageRange> zeroRange, String tag) {
        for (Locale.LanguageRange lr : zeroRange) {
            String range = lr.getRange();
            if (!range.equals("*")) {
                for (String rangeForRegex = range.replace("*", "\\p{Alnum}*"); !rangeForRegex.isEmpty(); rangeForRegex = truncateRange(rangeForRegex)) {
                    if (tag.matches(rangeForRegex)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static String truncateRange(String rangeForRegex) {
        int index = rangeForRegex.lastIndexOf(45);
        if (index >= 0) {
            String rangeForRegex2 = rangeForRegex.substring(0, index);
            int index2 = rangeForRegex2.lastIndexOf(45);
            if (index2 >= 0 && index2 == rangeForRegex2.length() - 2) {
                return rangeForRegex2.substring(0, rangeForRegex2.length() - 2);
            }
            return rangeForRegex2;
        }
        return String.EMPTY;
    }

    private static int splitRanges(List<Locale.LanguageRange> priorityList) {
        int size = priorityList.size();
        for (int index = 0; index < size; index++) {
            Locale.LanguageRange range = priorityList.get(index);
            if (range.getWeight() == 0.0d) {
                return index;
            }
        }
        return -1;
    }

    public static List<Locale.LanguageRange> parse(String ranges) {
        String ranges2;
        String r;
        double w;
        String ranges3;
        int i;
        int i2;
        String ranges4 = ranges.replace(" ", String.EMPTY).toLowerCase(Locale.ROOT);
        if (!ranges4.startsWith("accept-language:")) {
            ranges2 = ranges4;
        } else {
            ranges2 = ranges4.substring(16);
        }
        String[] langRanges = ranges2.split(",");
        List<Locale.LanguageRange> list = new ArrayList<>(langRanges.length);
        List<String> tempList = new ArrayList<>();
        int length = langRanges.length;
        int i3 = 0;
        int numOfRanges = 0;
        int numOfRanges2 = 0;
        while (numOfRanges2 < length) {
            String range = langRanges[numOfRanges2];
            int index = range.indexOf(";q=");
            if (index == -1) {
                r = range;
                w = 1.0d;
            } else {
                r = range.substring(i3, index);
                int index2 = index + 3;
                try {
                    w = Double.parseDouble(range.substring(index2));
                    if (w < 0.0d || w > 1.0d) {
                        throw new IllegalArgumentException("weight=" + w + " for language range \"" + r + "\". It must be between 0.0 and 1.0.");
                    }
                } catch (Exception e) {
                    throw new IllegalArgumentException("weight=\"" + range.substring(index2) + "\" for language range \"" + r + "\"");
                }
            }
            if (tempList.contains(r)) {
                ranges3 = ranges2;
            } else {
                Locale.LanguageRange lr = new Locale.LanguageRange(r, w);
                int index3 = numOfRanges;
                int j = 0;
                while (true) {
                    if (j >= numOfRanges) {
                        break;
                    }
                    if (list.get(j).getWeight() >= w) {
                        j++;
                    } else {
                        index3 = j;
                        break;
                    }
                }
                list.add(index3, lr);
                numOfRanges++;
                tempList.add(r);
                String equivalent = getEquivalentForRegionAndVariant(r);
                if (equivalent != null && !tempList.contains(equivalent)) {
                    list.add(index3 + 1, new Locale.LanguageRange(equivalent, w));
                    numOfRanges++;
                    tempList.add(equivalent);
                }
                String[] equivalents = getEquivalentsForLanguage(r);
                if (equivalents == null) {
                    ranges3 = ranges2;
                } else {
                    int length2 = equivalents.length;
                    ranges3 = ranges2;
                    int i4 = 0;
                    while (i4 < length2) {
                        String[] langRanges2 = langRanges;
                        String equiv = equivalents[i4];
                        if (tempList.contains(equiv)) {
                            i = length;
                            i2 = length2;
                        } else {
                            i = length;
                            i2 = length2;
                            list.add(index3 + 1, new Locale.LanguageRange(equiv, w));
                            numOfRanges++;
                            tempList.add(equiv);
                        }
                        String equivalent2 = getEquivalentForRegionAndVariant(equiv);
                        if (equivalent2 != null && !tempList.contains(equivalent2)) {
                            list.add(index3 + 1, new Locale.LanguageRange(equivalent2, w));
                            numOfRanges++;
                            tempList.add(equivalent2);
                        }
                        i4++;
                        length2 = i2;
                        langRanges = langRanges2;
                        length = i;
                    }
                }
            }
            numOfRanges2++;
            ranges2 = ranges3;
            langRanges = langRanges;
            length = length;
            i3 = 0;
        }
        return list;
    }

    private static String replaceFirstSubStringMatch(String range, String substr, String replacement) {
        int pos = range.indexOf(substr);
        if (pos == -1) {
            return range;
        }
        return range.substring(0, pos) + replacement + range.substring(substr.length() + pos);
    }

    private static String[] getEquivalentsForLanguage(String range) {
        String r = range;
        while (!r.isEmpty()) {
            if (LocaleEquivalentMaps.singleEquivMap.containsKey(r)) {
                String equiv = LocaleEquivalentMaps.singleEquivMap.get(r);
                return new String[]{replaceFirstSubStringMatch(range, r, equiv)};
            }
            if (LocaleEquivalentMaps.multiEquivsMap.containsKey(r)) {
                String[] equivs = LocaleEquivalentMaps.multiEquivsMap.get(r);
                String[] result = new String[equivs.length];
                for (int i = 0; i < equivs.length; i++) {
                    result[i] = replaceFirstSubStringMatch(range, r, equivs[i]);
                }
                return result;
            }
            int index = r.lastIndexOf(45);
            if (index != -1) {
                r = r.substring(0, index);
            } else {
                return null;
            }
        }
        return null;
    }

    private static String getEquivalentForRegionAndVariant(String range) {
        int extensionKeyIndex = getExtentionKeyIndex(range);
        for (String subtag : LocaleEquivalentMaps.regionVariantEquivMap.keySet()) {
            int index = range.indexOf(subtag);
            if (index != -1 && (extensionKeyIndex == Integer.MIN_VALUE || index <= extensionKeyIndex)) {
                int len = subtag.length() + index;
                if (range.length() == len || range.charAt(len) == '-') {
                    return replaceFirstSubStringMatch(range, subtag, LocaleEquivalentMaps.regionVariantEquivMap.get(subtag));
                }
            }
        }
        return null;
    }

    private static int getExtentionKeyIndex(String s) {
        char[] c = s.toCharArray();
        int index = Integer.MIN_VALUE;
        for (int i = 1; i < c.length; i++) {
            if (c[i] == '-') {
                if (i - index == 2) {
                    return index;
                }
                index = i;
            }
        }
        return Integer.MIN_VALUE;
    }

    public static List<Locale.LanguageRange> mapEquivalents(List<Locale.LanguageRange> priorityList, Map<String, List<String>> map) {
        if (priorityList.isEmpty()) {
            return new ArrayList();
        }
        if (map == null || map.isEmpty()) {
            return new ArrayList(priorityList);
        }
        Map<String, String> keyMap = new HashMap<>();
        for (String key : map.keySet()) {
            keyMap.put(key.toLowerCase(Locale.ROOT), key);
        }
        List<Locale.LanguageRange> list = new ArrayList<>();
        for (Locale.LanguageRange lr : priorityList) {
            String range = lr.getRange();
            String r = range;
            boolean hasEquivalent = false;
            while (true) {
                if (r.isEmpty()) {
                    break;
                }
                if (keyMap.containsKey(r)) {
                    hasEquivalent = true;
                    List<String> equivalents = map.get(keyMap.get(r));
                    if (equivalents != null) {
                        int len = r.length();
                        for (String equivalent : equivalents) {
                            list.add(new Locale.LanguageRange(equivalent.toLowerCase(Locale.ROOT) + range.substring(len), lr.getWeight()));
                        }
                    }
                } else {
                    int index = r.lastIndexOf(45);
                    if (index == -1) {
                        break;
                    }
                    r = r.substring(0, index);
                }
            }
            if (!hasEquivalent) {
                list.add(lr);
            }
        }
        return list;
    }

    private LocaleMatcher() {
    }
}
