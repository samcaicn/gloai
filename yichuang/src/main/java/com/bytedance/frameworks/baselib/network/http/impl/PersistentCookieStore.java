package com.bytedance.frameworks.baselib.network.http.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PersistentCookieStore implements CookieStore {
    private static final String SP_COOKIE_STORE = "cookieStore";
    private static final String SP_KEY_DELIMITER = "|";
    private static final String SP_KEY_DELIMITER_REGEX = "\\|";
    private static final String TAG = "PersistentCookieStore";
    private static final Map<String, String> memoryStore = new LinkedHashMap();
    private static String sCustomizedCookieStoreName;
    private final Map<URI, Set<SerializableHttpCookie>> allCookies;
    private final SharedPreferences cookieStore;

    public PersistentCookieStore(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.allCookies = new LinkedHashMap();
        String str = sCustomizedCookieStoreName;
        SharedPreferences sharedPreferences = context2.getSharedPreferences(str == null ? SP_COOKIE_STORE : str, Build.VERSION.SDK_INT < 11 ? 0 : 4);
        this.cookieStore = sharedPreferences;
        loadAllFromPersistence(sharedPreferences.getAll(), true);
        loadAllFromPersistence(memoryStore, false);
    }

    private boolean checkDomainsMatch(String str, String str2) {
        if (!str2.equals(str)) {
            if (!str2.endsWith("." + str)) {
                return false;
            }
        }
        return true;
    }

    private boolean checkPathsMatch(String str, String str2) {
        return str2.equals(str) || (str2.startsWith(str) && str.charAt(str.length() - 1) == '/') || (str2.startsWith(str) && str2.substring(str.length()).charAt(0) == '/');
    }

    private static URI cookieUri(URI uri, HttpCookie httpCookie) {
        if (httpCookie.getDomain() == null) {
            return uri;
        }
        String domain = httpCookie.getDomain();
        if (domain.charAt(0) == '.') {
            domain = domain.substring(1);
        }
        try {
            return new URI(HttpHost.DEFAULT_SCHEME_NAME, domain, httpCookie.getPath() == null ? "/" : httpCookie.getPath(), null);
        } catch (URISyntaxException e) {
            Log.w(TAG, e);
            return uri;
        }
    }

    private List<HttpCookie> getValidCookies(URI uri) {
        ArrayList arrayList = new ArrayList();
        Iterator<URI> it = this.allCookies.keySet().iterator();
        while (it.hasNext()) {
            URI uri2 = (URI) ZeusTransformUtils.preCheckCast(it.next(), URI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (checkDomainsMatch(uri2.getHost(), uri.getHost()) && checkPathsMatch(uri2.getPath(), uri.getPath())) {
                arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(this.allCookies.get(uri2), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            SerializableHttpCookie serializableHttpCookie = (SerializableHttpCookie) ZeusTransformUtils.preCheckCast(it2.next(), SerializableHttpCookie.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (serializableHttpCookie.hasExpired()) {
                arrayList3.add(serializableHttpCookie);
            } else {
                arrayList2.add(serializableHttpCookie.getHttpCookie());
            }
        }
        if (!arrayList3.isEmpty()) {
            removeFromPersistence(uri, arrayList3);
        }
        return arrayList2;
    }

    private synchronized void loadAllFromPersistence(Map<String, ?> map, boolean z) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        try {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                try {
                    URI uri = new URI(((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).split(SP_KEY_DELIMITER_REGEX, 2)[0]);
                    SerializableHttpCookie decode = SerializableHttpCookie.decode((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    Set<SerializableHttpCookie> set = (Set) ZeusTransformUtils.preCheckCast(this.allCookies.get(uri), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (set == null) {
                        set = new HashSet<>();
                        this.allCookies.put(uri, set);
                    }
                    if (decode != null) {
                        set.add(decode);
                    }
                } catch (URISyntaxException e) {
                    e.printStackTrace();
                }
            }
            if (z) {
                ThreadPlus.submitRunnable(new Runnable() { // from class: com.bytedance.frameworks.baselib.network.http.impl.PersistentCookieStore.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            PersistentCookieStore.this.tryMvHttpsCookies2HttpCookie();
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void removeAllFromPersistence() {
        this.cookieStore.edit().clear().apply();
        memoryStore.clear();
    }

    private void removeFromPersistence(URI uri, SerializableHttpCookie serializableHttpCookie) {
        SharedPreferences.Editor edit = this.cookieStore.edit();
        String str = uri.toString() + SP_KEY_DELIMITER + serializableHttpCookie.getHttpCookie().getName();
        edit.remove(str);
        edit.apply();
        memoryStore.remove(str);
    }

    private void removeFromPersistence(URI uri, List<SerializableHttpCookie> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SharedPreferences.Editor edit = this.cookieStore.edit();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = uri.toString() + SP_KEY_DELIMITER + ((SerializableHttpCookie) ZeusTransformUtils.preCheckCast(it.next(), SerializableHttpCookie.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHttpCookie().getName();
            edit.remove(str);
            memoryStore.remove(str);
        }
        edit.apply();
    }

    private void saveToPersistence(URI uri, SerializableHttpCookie serializableHttpCookie) {
        String str = uri.toString() + SP_KEY_DELIMITER + serializableHttpCookie.getHttpCookie().getName();
        String encode = serializableHttpCookie.encode();
        if (serializableHttpCookie.getHttpCookie().getMaxAge() <= 0) {
            memoryStore.put(str, encode);
            return;
        }
        SharedPreferences.Editor edit = this.cookieStore.edit();
        edit.putString(str, encode);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void tryMvHttpsCookies2HttpCookie() {
        Map<URI, Set<SerializableHttpCookie>> map;
        Map<URI, Set<SerializableHttpCookie>> map2 = this.allCookies;
        if (map2 != null && !map2.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<Map.Entry<URI, Set<SerializableHttpCookie>>> it = this.allCookies.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (entry != null) {
                    URI uri = (URI) ZeusTransformUtils.preCheckCast(entry.getKey(), URI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (uri.getScheme() != null && uri.getScheme().equals("https")) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (linkedHashMap.isEmpty()) {
                return;
            }
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (entry2 != null) {
                    URI uri2 = (URI) ZeusTransformUtils.preCheckCast(entry2.getKey(), URI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Set<SerializableHttpCookie> set = (Set) ZeusTransformUtils.preCheckCast(entry2.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    try {
                        URI uri3 = new URI(uri2.toString().replace("https:", "http:"));
                        Set set2 = (Set) ZeusTransformUtils.preCheckCast(this.allCookies.get(uri3), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (set2 != null && !set2.isEmpty()) {
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            Iterator it3 = set2.iterator();
                            while (it3.hasNext()) {
                                SerializableHttpCookie serializableHttpCookie = (SerializableHttpCookie) ZeusTransformUtils.preCheckCast(it3.next(), SerializableHttpCookie.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                boolean z = false;
                                Iterator<SerializableHttpCookie> it4 = set.iterator();
                                while (it4.hasNext()) {
                                    SerializableHttpCookie serializableHttpCookie2 = (SerializableHttpCookie) ZeusTransformUtils.preCheckCast(it4.next(), SerializableHttpCookie.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                    if (serializableHttpCookie != null && serializableHttpCookie2 != null && serializableHttpCookie.getHttpCookie().equals(serializableHttpCookie2.getHttpCookie()) && serializableHttpCookie2.getWhenCreated().longValue() >= serializableHttpCookie.getWhenCreated().longValue()) {
                                        linkedHashSet.add(serializableHttpCookie2);
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    linkedHashSet.add(serializableHttpCookie);
                                }
                            }
                            Iterator<SerializableHttpCookie> it5 = set.iterator();
                            while (it5.hasNext()) {
                                SerializableHttpCookie serializableHttpCookie3 = (SerializableHttpCookie) ZeusTransformUtils.preCheckCast(it5.next(), SerializableHttpCookie.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                if (!linkedHashSet.contains(serializableHttpCookie3)) {
                                    linkedHashSet.add(serializableHttpCookie3);
                                }
                            }
                            this.allCookies.remove(uri2);
                            this.allCookies.put(uri3, linkedHashSet);
                        }
                        this.allCookies.remove(uri2);
                        this.allCookies.put(uri3, set);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
            try {
                map = this.allCookies;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            if (map != null && !map.isEmpty()) {
                SharedPreferences.Editor edit = this.cookieStore.edit();
                edit.clear();
                Iterator<Map.Entry<URI, Set<SerializableHttpCookie>>> it6 = this.allCookies.entrySet().iterator();
                while (it6.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) ZeusTransformUtils.preCheckCast(it6.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    URI uri4 = (URI) ZeusTransformUtils.preCheckCast(entry3.getKey(), URI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Iterator it7 = ((Set) ZeusTransformUtils.preCheckCast(entry3.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                    while (it7.hasNext()) {
                        SerializableHttpCookie serializableHttpCookie4 = (SerializableHttpCookie) ZeusTransformUtils.preCheckCast(it7.next(), SerializableHttpCookie.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        String str = uri4.toString() + SP_KEY_DELIMITER + serializableHttpCookie4.getHttpCookie().getName();
                        String encode = serializableHttpCookie4.encode();
                        if (serializableHttpCookie4.getHttpCookie().getMaxAge() > 0) {
                            edit.putString(str, encode);
                        } else {
                            memoryStore.put(str, encode);
                        }
                    }
                }
                SharedPrefsEditorCompat.apply(edit);
            }
        }
    }

    public static void useCustomizedCookieStoreName() {
        sCustomizedCookieStoreName = "ttnetCookieStore";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.impl.CookieStore
    public synchronized void add(URI uri, HttpCookie httpCookie) {
        URI cookieUri = cookieUri(uri, httpCookie);
        Set<SerializableHttpCookie> set = (Set) ZeusTransformUtils.preCheckCast(this.allCookies.get(cookieUri), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SerializableHttpCookie serializableHttpCookie = new SerializableHttpCookie(httpCookie);
        if (set == null) {
            set = new HashSet<>();
            this.allCookies.put(cookieUri, set);
        } else {
            set.remove(serializableHttpCookie);
        }
        set.add(serializableHttpCookie);
        saveToPersistence(cookieUri, serializableHttpCookie);
    }

    @Override // com.bytedance.frameworks.baselib.network.http.impl.CookieStore
    public synchronized List<HttpCookie> get(URI uri) {
        return getValidCookies(uri);
    }

    @Override // com.bytedance.frameworks.baselib.network.http.impl.CookieStore
    public synchronized List<HttpCookie> getCookies() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<URI> it = this.allCookies.keySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(getValidCookies((URI) ZeusTransformUtils.preCheckCast(it.next(), URI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
        return arrayList;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.impl.CookieStore
    public synchronized List<URI> getURIs() {
        return new ArrayList(this.allCookies.keySet());
    }

    @Override // com.bytedance.frameworks.baselib.network.http.impl.CookieStore
    public synchronized boolean remove(URI uri, HttpCookie httpCookie) {
        boolean remove;
        Set set = (Set) ZeusTransformUtils.preCheckCast(this.allCookies.get(uri), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SerializableHttpCookie serializableHttpCookie = new SerializableHttpCookie(httpCookie);
        remove = set != null ? set.remove(serializableHttpCookie) : false;
        if (remove) {
            removeFromPersistence(uri, serializableHttpCookie);
        }
        return remove;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.impl.CookieStore
    public synchronized boolean removeAll() {
        this.allCookies.clear();
        removeAllFromPersistence();
        return true;
    }
}
