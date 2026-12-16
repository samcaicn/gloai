package com.bytedance.common.jato.boost;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.Jato;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.TreeMap;

/* compiled from: CpuFreqFetcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static int[] a = null;
    private static int[] b = null;
    private static long c = -1;
    private static TreeMap<Long, LinkedList<Integer>> d = new TreeMap<>();
    private static volatile boolean e = false;
    private static volatile boolean f = false;

    public static synchronized boolean a() {
        BufferedReader bufferedReader;
        Throwable th;
        boolean z;
        int i;
        BufferedReader bufferedReader2;
        synchronized (a.class) {
            if (e) {
                return f;
            }
            boolean z2 = false;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"), 50);
                    int i2 = 0;
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            if (readLine.startsWith("processor")) {
                                i2++;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            throw th;
                        }
                    }
                    bufferedReader.close();
                    Jato.getListener().onDebugInfo("default cpu number: " + i2);
                    i = 0;
                    for (int i3 = 0; i3 < i2; i3++) {
                        try {
                            try {
                                bufferedReader2 = new BufferedReader(new FileReader("/sys/devices/system/cpu/cpu" + i3 + "/cpufreq/scaling_available_frequencies"), 5);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (FileNotFoundException unused) {
                        }
                        try {
                            String readLine2 = bufferedReader2.readLine();
                            String substring = readLine2.substring(0, readLine2.length() - 1);
                            i++;
                            long max = Math.max(Long.parseLong(substring.substring(substring.lastIndexOf(" ") + 1)), Long.parseLong(substring.substring(0, substring.indexOf(" "))));
                            c = Math.max(c, max);
                            Jato.getListener().onDebugInfo("cpu num: " + i3 + ", maxFreq: " + max);
                            LinkedList<Integer> linkedList = (LinkedList) ZeusTransformUtils.preCheckCast(d.get(Long.valueOf(max)), LinkedList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (linkedList == null) {
                                linkedList = new LinkedList<>();
                                d.put(Long.valueOf(max), linkedList);
                            }
                            linkedList.add(Integer.valueOf(i3));
                            bufferedReader2.close();
                            bufferedReader = bufferedReader2;
                        } catch (FileNotFoundException unused2) {
                            bufferedReader = bufferedReader2;
                            Jato.getListener().onDebugInfo("not found in cpu core: " + i2);
                            bufferedReader.close();
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader = bufferedReader2;
                            bufferedReader.close();
                            throw th;
                        }
                    }
                    Jato.getListener().onDebugInfo("maxFreq in all cpu core: " + c + " real cpu core num is: " + i);
                } catch (Throwable th5) {
                    th = th5;
                }
                if (i < 4) {
                    Jato.getListener().onDebugInfo("the number of cpu is smaller than 4, stop cpuset!");
                    return false;
                }
                LinkedList linkedList2 = new LinkedList();
                LinkedList linkedList3 = new LinkedList();
                try {
                    if (i == 4) {
                        Iterator<LinkedList<Integer>> it = d.values().iterator();
                        boolean z3 = true;
                        while (it.hasNext()) {
                            LinkedList linkedList4 = (LinkedList) ZeusTransformUtils.preCheckCast(it.next(), LinkedList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (!z3) {
                                linkedList3.addAll(linkedList4);
                            } else {
                                if (linkedList4.size() != 2) {
                                    Jato.getListener().onDebugInfo("the number of cpu is 4, but number of small cpu core is more then 2, stop cpuset!");
                                    z = false;
                                    break;
                                }
                                linkedList2.addAll(linkedList4);
                            }
                            z3 = false;
                        }
                    } else {
                        Iterator<LinkedList<Integer>> it2 = d.values().iterator();
                        int i4 = i / 2;
                        boolean z4 = true;
                        while (it2.hasNext()) {
                            LinkedList linkedList5 = (LinkedList) ZeusTransformUtils.preCheckCast(it2.next(), LinkedList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (z4) {
                                linkedList2.addAll(linkedList5);
                            } else {
                                linkedList3.addAll(linkedList5);
                            }
                            if (linkedList2.size() >= i4) {
                                z4 = false;
                            }
                        }
                    }
                    z = true;
                    if (z) {
                        try {
                            a = new int[linkedList2.size()];
                            for (int i5 = 0; i5 < linkedList2.size(); i5++) {
                                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(linkedList2.get(i5), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                                Jato.getListener().onDebugInfo("little cpu core: " + intValue);
                                a[i5] = intValue;
                            }
                            b = new int[linkedList3.size()];
                            for (int i6 = 0; i6 < linkedList3.size(); i6++) {
                                int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(linkedList3.get(i6), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                                Jato.getListener().onDebugInfo("big cpu core: " + intValue2);
                                b[i6] = intValue2;
                            }
                        } catch (Throwable th6) {
                            z2 = z;
                            th = th6;
                            try {
                                Jato.getListener().onErrorInfo("error when init", th);
                                z = z2;
                                return z;
                            } finally {
                                f = z2;
                                e = true;
                            }
                        }
                    }
                    f = z;
                    e = true;
                } catch (Throwable th7) {
                    th = th7;
                    z2 = true;
                }
                return z;
            } catch (Throwable th8) {
                bufferedReader = null;
                th = th8;
            }
        }
    }

    public static int[] b() {
        return a;
    }

    public static int[] c() {
        return b;
    }
}
