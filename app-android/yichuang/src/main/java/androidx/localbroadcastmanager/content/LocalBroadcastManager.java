package androidx.localbroadcastmanager.content;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LocalBroadcastManager {
    private static final boolean DEBUG = false;
    static final int MSG_EXEC_PENDING_BROADCASTS = 1;
    private static final String TAG = "LocalBroadcastManager";
    private static com.volcengine.zeus.LocalBroadcastManager mInstance;
    private static final Object mLock = null;
    private final HashMap<String, ArrayList<ReceiverRecord>> mActions;
    private final Context mAppContext;
    private final Handler mHandler;
    private final ArrayList<BroadcastRecord> mPendingBroadcasts;
    private final HashMap<BroadcastReceiver, ArrayList<ReceiverRecord>> mReceivers;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static final class ReceiverRecord {
        boolean broadcasting;
        boolean dead;
        final IntentFilter filter;
        final PluginBroadcastReceiver receiver;

        ReceiverRecord(IntentFilter intentFilter, PluginBroadcastReceiver pluginBroadcastReceiver) {
            this.filter = intentFilter;
            this.receiver = pluginBroadcastReceiver;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.receiver);
            sb.append(" filter=");
            sb.append(this.filter);
            if (this.dead) {
                sb.append(" DEAD");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static final class BroadcastRecord {
        final Intent intent;
        final ArrayList<ReceiverRecord> receivers;

        BroadcastRecord(Intent intent, ArrayList<ReceiverRecord> arrayList) {
            this.intent = intent;
            this.receivers = arrayList;
        }
    }

    static {
        com.volcengine.zeus.LocalBroadcastManager.mLock = new Object();
    }

    public static com.volcengine.zeus.LocalBroadcastManager getInstance(Context context) {
        com.volcengine.zeus.LocalBroadcastManager localBroadcastManager;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        synchronized (com.volcengine.zeus.LocalBroadcastManager.mLock) {
            if (com.volcengine.zeus.LocalBroadcastManager.mInstance == null) {
                com.volcengine.zeus.LocalBroadcastManager.mInstance = new com.volcengine.zeus.LocalBroadcastManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            }
            localBroadcastManager = com.volcengine.zeus.LocalBroadcastManager.mInstance;
        }
        return localBroadcastManager;
    }

    private LocalBroadcastManager(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ((com.volcengine.zeus.LocalBroadcastManager) this).mReceivers = new HashMap();
        ((com.volcengine.zeus.LocalBroadcastManager) this).mActions = new HashMap();
        ((com.volcengine.zeus.LocalBroadcastManager) this).mPendingBroadcasts = new ArrayList();
        ((com.volcengine.zeus.LocalBroadcastManager) this).mAppContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        ((com.volcengine.zeus.LocalBroadcastManager) this).mHandler = new Handler(context2.getMainLooper()) { // from class: androidx.localbroadcastmanager.content.LocalBroadcastManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    this.executePendingBroadcasts();
                } else {
                    super.handleMessage(message);
                }
            }
        };
    }

    public void registerReceiver(PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter) {
        synchronized (((com.volcengine.zeus.LocalBroadcastManager) this).mReceivers) {
            ReceiverRecord receiverRecord = new ReceiverRecord(intentFilter, pluginBroadcastReceiver);
            ArrayList arrayList = (ArrayList) ZeusTransformUtils.preCheckCast(((com.volcengine.zeus.LocalBroadcastManager) this).mReceivers.get(pluginBroadcastReceiver), ArrayList.class, "com.byted.broadcast.lite");
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                ((com.volcengine.zeus.LocalBroadcastManager) this).mReceivers.put(pluginBroadcastReceiver, arrayList);
            }
            arrayList.add(receiverRecord);
            for (int i = 0; i < intentFilter.countActions(); i++) {
                String action = intentFilter.getAction(i);
                ArrayList arrayList2 = (ArrayList) ZeusTransformUtils.preCheckCast(((com.volcengine.zeus.LocalBroadcastManager) this).mActions.get(action), ArrayList.class, "com.byted.broadcast.lite");
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                    ((com.volcengine.zeus.LocalBroadcastManager) this).mActions.put(action, arrayList2);
                }
                arrayList2.add(receiverRecord);
            }
        }
    }

    public void unregisterReceiver(PluginBroadcastReceiver pluginBroadcastReceiver) {
        synchronized (((com.volcengine.zeus.LocalBroadcastManager) this).mReceivers) {
            ArrayList arrayList = (ArrayList) ZeusTransformUtils.preCheckCast(((com.volcengine.zeus.LocalBroadcastManager) this).mReceivers.remove(pluginBroadcastReceiver), ArrayList.class, "com.byted.broadcast.lite");
            if (arrayList == null) {
                return;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ReceiverRecord receiverRecord = (ReceiverRecord) ZeusTransformUtils.preCheckCast(arrayList.get(size), ReceiverRecord.class, "com.byted.broadcast.lite");
                receiverRecord.dead = true;
                for (int i = 0; i < receiverRecord.filter.countActions(); i++) {
                    String action = receiverRecord.filter.getAction(i);
                    ArrayList arrayList2 = (ArrayList) ZeusTransformUtils.preCheckCast(((com.volcengine.zeus.LocalBroadcastManager) this).mActions.get(action), ArrayList.class, "com.byted.broadcast.lite");
                    if (arrayList2 != null) {
                        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                            ReceiverRecord receiverRecord2 = (ReceiverRecord) ZeusTransformUtils.preCheckCast(arrayList2.get(size2), ReceiverRecord.class, "com.byted.broadcast.lite");
                            if (receiverRecord2.receiver == pluginBroadcastReceiver) {
                                receiverRecord2.dead = true;
                                arrayList2.remove(size2);
                            }
                        }
                        if (arrayList2.size() <= 0) {
                            ((com.volcengine.zeus.LocalBroadcastManager) this).mActions.remove(action);
                        }
                    }
                }
            }
        }
    }

    public boolean sendBroadcast(Intent intent) {
        int i;
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2;
        synchronized (((com.volcengine.zeus.LocalBroadcastManager) this).mReceivers) {
            String action = intent.getAction();
            String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(((com.volcengine.zeus.LocalBroadcastManager) this).mAppContext.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            boolean z = (intent.getFlags() & 8) != 0;
            if (z) {
                Log.v(TAG, "Resolving type " + resolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
            }
            ArrayList arrayList3 = (ArrayList) ZeusTransformUtils.preCheckCast(((com.volcengine.zeus.LocalBroadcastManager) this).mActions.get(intent.getAction()), ArrayList.class, "com.byted.broadcast.lite");
            if (arrayList3 != null) {
                if (z) {
                    Log.v(TAG, "Action list: " + arrayList3);
                }
                ArrayList arrayList4 = null;
                int i2 = 0;
                while (i2 < arrayList3.size()) {
                    ReceiverRecord receiverRecord = (ReceiverRecord) ZeusTransformUtils.preCheckCast(arrayList3.get(i2), ReceiverRecord.class, "com.byted.broadcast.lite");
                    if (z) {
                        Log.v(TAG, "Matching against filter " + receiverRecord.filter);
                    }
                    if (receiverRecord.broadcasting) {
                        if (z) {
                            Log.v(TAG, "  Filter's target already added");
                        }
                        i = i2;
                        arrayList2 = arrayList3;
                        str = action;
                        str2 = resolveTypeIfNeeded;
                        arrayList = arrayList4;
                    } else {
                        i = i2;
                        str = action;
                        arrayList = arrayList4;
                        arrayList2 = arrayList3;
                        str2 = resolveTypeIfNeeded;
                        int match = receiverRecord.filter.match(action, resolveTypeIfNeeded, scheme, data, categories, TAG);
                        if (match >= 0) {
                            if (z) {
                                Log.v(TAG, "  Filter matched!  match=0x" + Integer.toHexString(match));
                            }
                            arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                            arrayList4.add(receiverRecord);
                            receiverRecord.broadcasting = true;
                            i2 = i + 1;
                            action = str;
                            arrayList3 = arrayList2;
                            resolveTypeIfNeeded = str2;
                        } else if (z) {
                            Log.v(TAG, "  Filter did not match: " + (match != -4 ? match != -3 ? match != -2 ? match != -1 ? "unknown reason" : "type" : "data" : "action" : "category"));
                        }
                    }
                    arrayList4 = arrayList;
                    i2 = i + 1;
                    action = str;
                    arrayList3 = arrayList2;
                    resolveTypeIfNeeded = str2;
                }
                ArrayList arrayList5 = arrayList4;
                if (arrayList5 != null) {
                    for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                        ((ReceiverRecord) ZeusTransformUtils.preCheckCast(arrayList5.get(i3), ReceiverRecord.class, "com.byted.broadcast.lite")).broadcasting = false;
                    }
                    ((com.volcengine.zeus.LocalBroadcastManager) this).mPendingBroadcasts.add(new BroadcastRecord(intent, arrayList5));
                    if (!((com.volcengine.zeus.LocalBroadcastManager) this).mHandler.hasMessages(1)) {
                        ((com.volcengine.zeus.LocalBroadcastManager) this).mHandler.sendEmptyMessage(1);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    public void sendBroadcastSync(Intent intent) {
        if (sendBroadcast(intent)) {
            executePendingBroadcasts();
        }
    }

    void executePendingBroadcasts() {
        int size;
        BroadcastRecord[] broadcastRecordArr;
        while (true) {
            synchronized (((com.volcengine.zeus.LocalBroadcastManager) this).mReceivers) {
                size = ((com.volcengine.zeus.LocalBroadcastManager) this).mPendingBroadcasts.size();
                if (size <= 0) {
                    return;
                }
                broadcastRecordArr = new BroadcastRecord[size];
                ((com.volcengine.zeus.LocalBroadcastManager) this).mPendingBroadcasts.toArray(broadcastRecordArr);
                ((com.volcengine.zeus.LocalBroadcastManager) this).mPendingBroadcasts.clear();
            }
            for (int i = 0; i < size; i++) {
                BroadcastRecord broadcastRecord = broadcastRecordArr[i];
                int size2 = broadcastRecord.receivers.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ReceiverRecord receiverRecord = (ReceiverRecord) ZeusTransformUtils.preCheckCast(broadcastRecord.receivers.get(i2), ReceiverRecord.class, "com.byted.broadcast.lite");
                    if (!receiverRecord.dead) {
                        receiverRecord.receiver.onReceive(((com.volcengine.zeus.LocalBroadcastManager) this).mAppContext, broadcastRecord.intent);
                    }
                }
            }
        }
    }
}
