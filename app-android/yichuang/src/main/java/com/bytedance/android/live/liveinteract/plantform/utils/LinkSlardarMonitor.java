package com.bytedance.android.live.liveinteract.plantform.utils;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.linkpk.a;
import com.bytedance.android.live.linkpk.d;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.c.c;
import com.bytedance.android.live.liveinteract.videotalk.DiffCallBack;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dq;
import com.bytedance.android.livesdk.u.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LinkSlardarMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010'\u001a\u00020(2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010*H\u0003J\u001c\u0010+\u001a\u00020(2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010*H\u0007J\u0018\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020&H\u0007J\u0010\u00100\u001a\u00020(2\u0006\u0010-\u001a\u00020.H\u0007J\u0018\u00101\u001a\u00020(2\u0006\u00102\u001a\u00020\u00042\u0006\u0010-\u001a\u00020.H\u0007J&\u00103\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020.2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0004H\u0007J\u001c\u00108\u001a\u00020(2\u0006\u00106\u001a\u00020.2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u00109\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u000105H\u0007J\u0010\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020&H\u0007J\u0012\u0010<\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u000105H\u0007J\u001a\u0010<\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020.H\u0007J\b\u0010=\u001a\u00020(H\u0007J\u0010\u0010=\u001a\u00020(2\u0006\u00106\u001a\u00020.H\u0007J\b\u0010>\u001a\u00020(H\u0007J@\u0010>\u001a\u00020(2\u0006\u00106\u001a\u00020.2\u0006\u0010?\u001a\u00020&2\u0006\u0010@\u001a\u00020&2\u0006\u0010A\u001a\u00020&2\u0006\u0010B\u001a\u00020&2\u0006\u0010C\u001a\u00020&2\u0006\u0010D\u001a\u00020\u0004H\u0007J\u0012\u0010E\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u000105H\u0007J\u001a\u0010E\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020.H\u0007J\u001a\u0010F\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\b\u00102\u001a\u0004\u0018\u00010\u0004H\u0007J\u0010\u0010G\u001a\u00020(2\u0006\u0010-\u001a\u00020.H\u0007J\u0010\u0010H\u001a\u00020(2\u0006\u0010-\u001a\u00020.H\u0007J\u001a\u0010H\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\b\u0010I\u001a\u0004\u0018\u00010\u0004H\u0007J\u0018\u0010J\u001a\u00020(2\u0006\u0010K\u001a\u00020\u00042\u0006\u0010/\u001a\u00020&H\u0007J \u0010J\u001a\u00020(2\u0006\u0010K\u001a\u00020\u00042\u0006\u0010/\u001a\u00020&2\u0006\u00106\u001a\u00020.H\u0007J\"\u0010L\u001a\u00020(2\u0006\u0010K\u001a\u00020\u00042\u0006\u0010/\u001a\u00020&2\b\u00104\u001a\u0004\u0018\u000105H\u0007J*\u0010L\u001a\u00020(2\u0006\u0010K\u001a\u00020\u00042\u0006\u0010/\u001a\u00020&2\b\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020.H\u0007J\u0010\u0010M\u001a\u00020(2\u0006\u0010N\u001a\u00020\u0004H\u0007J\u0018\u0010M\u001a\u00020(2\u0006\u0010N\u001a\u00020\u00042\u0006\u00106\u001a\u00020.H\u0007J\u001a\u0010O\u001a\u00020(2\u0006\u0010N\u001a\u00020\u00042\b\u00104\u001a\u0004\u0018\u000105H\u0007J\"\u0010O\u001a\u00020(2\u0006\u0010N\u001a\u00020\u00042\b\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020.H\u0007J\u0012\u0010P\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u000105H\u0007J\u001a\u0010P\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020.H\u0007J\b\u0010Q\u001a\u00020(H\u0007J\u0010\u0010Q\u001a\u00020(2\u0006\u00106\u001a\u00020.H\u0007J\u001a\u0010R\u001a\u00020(2\u0006\u0010N\u001a\u00020\u00042\b\u00104\u001a\u0004\u0018\u000105H\u0007J\u0010\u0010S\u001a\u00020(2\u0006\u0010N\u001a\u00020\u0004H\u0007J\u0010\u0010T\u001a\u00020(2\u0006\u0010N\u001a\u00020\u0004H\u0007J\u0012\u0010U\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u000105H\u0007J3\u0010U\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020.2\u0006\u00107\u001a\u00020\u00042\n\b\u0002\u0010V\u001a\u0004\u0018\u00010WH\u0007¢\u0006\u0002\u0010XJ\b\u0010Y\u001a\u00020(H\u0007J\u0018\u0010Y\u001a\u00020(2\u0006\u00106\u001a\u00020.2\u0006\u00107\u001a\u00020\u0004H\u0007J\u0010\u0010Z\u001a\u00020(2\u0006\u0010[\u001a\u00020\u0004H\u0007J,\u0010\\\u001a\u00020(2\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020`2\b\u00104\u001a\u0004\u0018\u0001052\b\b\u0002\u0010a\u001a\u00020WH\u0007J\"\u0010b\u001a\u00020(2\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020`2\b\b\u0002\u0010a\u001a\u00020WH\u0007J\u0018\u0010c\u001a\u00020(2\u0006\u0010d\u001a\u00020\u00042\u0006\u0010e\u001a\u00020WH\u0007J\u0010\u0010f\u001a\u00020(2\u0006\u0010d\u001a\u00020\u0004H\u0007J\"\u0010g\u001a\u00020(2\u0010\u0010h\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010j\u0018\u00010i2\u0006\u0010k\u001a\u00020WH\u0007J \u0010l\u001a\u00020(2\u0006\u0010m\u001a\u00020&2\u0006\u0010k\u001a\u00020W2\u0006\u0010n\u001a\u00020WH\u0007J'\u0010o\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\b\u0010p\u001a\u0004\u0018\u00010\u00042\b\u0010;\u001a\u0004\u0018\u00010&¢\u0006\u0002\u0010qJc\u0010r\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\b\b\u0002\u0010s\u001a\u00020\u00042\n\b\u0002\u0010p\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010u\u001a\u00020.2\n\b\u0002\u0010v\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010;\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010w\u001a\u00020WH\u0007¢\u0006\u0002\u0010xJM\u0010y\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\b\b\u0002\u0010s\u001a\u00020\u00042\n\b\u0002\u0010p\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010v\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010;\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010z\u001a\u00020WH\u0007¢\u0006\u0002\u0010{JA\u0010|\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\b\b\u0002\u0010s\u001a\u00020\u00042\b\b\u0002\u0010}\u001a\u00020&2\n\b\u0002\u0010p\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010;\u001a\u0004\u0018\u00010&H\u0007¢\u0006\u0002\u0010~JT\u0010\u007f\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\b\b\u0002\u0010s\u001a\u00020\u00042\u0006\u0010v\u001a\u00020\u00042\n\b\u0002\u0010p\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010}\u001a\u00020&2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010z\u001a\u00020WH\u0007¢\u0006\u0003\u0010\u0080\u0001J\u001a\u0010\u0081\u0001\u001a\u00020(2\u0006\u0010N\u001a\u00020\u00042\u0007\u0010\u0082\u0001\u001a\u00020&H\u0007J'\u0010\u0083\u0001\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u0001052\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010*H\u0007J\u0011\u0010\u0084\u0001\u001a\u00020(2\u0006\u0010N\u001a\u00020\u0004H\u0007J\u0019\u0010\u0084\u0001\u001a\u00020(2\u0006\u0010N\u001a\u00020\u00042\u0006\u00106\u001a\u00020.H\u0007J\u001b\u0010\u0085\u0001\u001a\u00020(2\u0006\u0010N\u001a\u00020\u00042\b\u00104\u001a\u0004\u0018\u000105H\u0007J#\u0010\u0085\u0001\u001a\u00020(2\u0006\u0010N\u001a\u00020\u00042\b\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020.H\u0007J\t\u0010\u0086\u0001\u001a\u00020(H\u0007J\u001b\u0010\u0087\u0001\u001a\u00020(2\u0007\u0010\u0088\u0001\u001a\u00020\u00042\u0007\u0010\u0089\u0001\u001a\u00020\u0004H\u0007J\t\u0010\u008a\u0001\u001a\u00020(H\u0007J'\u0010\u008b\u0001\u001a\u00020(2\u0007\u0010\u008c\u0001\u001a\u00020.2\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0007J\u001e\u0010\u0090\u0001\u001a\u00020(2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\t\b\u0002\u0010\u0091\u0001\u001a\u00020.H\u0007J'\u0010\u0092\u0001\u001a\u00020(2\u0007\u0010\u008c\u0001\u001a\u00020.2\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0007J%\u0010\u0093\u0001\u001a\u00020(2\u0007\u0010\u0094\u0001\u001a\u00020\u00042\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u0095\u0001\u001a\u00020.H\u0007J%\u0010\u0096\u0001\u001a\u00020(2\u0007\u0010\u0094\u0001\u001a\u00020\u00042\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u0095\u0001\u001a\u00020.H\u0007J'\u0010\u0097\u0001\u001a\u00020(2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u0098\u0001\u001a\u00020W2\t\b\u0002\u0010\u0099\u0001\u001a\u00020\u0004H\u0007J'\u0010\u009a\u0001\u001a\u00020(2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u009b\u0001\u001a\u00020W2\t\b\u0002\u0010\u0099\u0001\u001a\u00020\u0004H\u0007J'\u0010\u009c\u0001\u001a\u00020(2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u009b\u0001\u001a\u00020W2\t\b\u0002\u0010\u0099\u0001\u001a\u00020\u0004H\u0007J\u001c\u0010\u009d\u0001\u001a\u00020(2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u0098\u0001\u001a\u00020WH\u0007J\u001e\u0010\u009e\u0001\u001a\u00020(2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u000b\b\u0002\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0004J-\u0010\u009f\u0001\u001a\u00020(2\u0007\u0010\u0094\u0001\u001a\u00020\u00042\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010WH\u0007¢\u0006\u0003\u0010 \u0001J-\u0010¡\u0001\u001a\u00020(2\u0007\u0010\u0094\u0001\u001a\u00020\u00042\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010WH\u0007¢\u0006\u0003\u0010 \u0001J\u0013\u0010¢\u0001\u001a\u00020(2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0007J'\u0010£\u0001\u001a\u00020(2\u0007\u0010\u008c\u0001\u001a\u00020.2\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0007J'\u0010¤\u0001\u001a\u00020(2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u0095\u0001\u001a\u00020.2\t\b\u0002\u0010¥\u0001\u001a\u00020WH\u0007J\u0013\u0010¦\u0001\u001a\u00020(2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0007J\u0013\u0010§\u0001\u001a\u00020(2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0007J%\u0010¨\u0001\u001a\u00020(2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u0098\u0001\u001a\u00020W2\u0007\u0010\u0099\u0001\u001a\u00020\u0004H\u0007J\u0013\u0010©\u0001\u001a\u00020(2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0007J\u001e\u0010ª\u0001\u001a\u00020(2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u000b\b\u0002\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0004J\u0011\u0010«\u0001\u001a\u00020(2\u0006\u0010I\u001a\u00020\u0004H\u0007J\u001c\u0010¬\u0001\u001a\u00020(2\u0007\u0010\u0094\u0001\u001a\u00020\u00042\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0007J\u001c\u0010\u00ad\u0001\u001a\u00020(2\u0007\u0010\u0094\u0001\u001a\u00020\u00042\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0007J\u0013\u0010®\u0001\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u000105H\u0007J\u001a\u0010¯\u0001\u001a\u00020(2\u0007\u0010°\u0001\u001a\u00020.2\u0006\u0010]\u001a\u00020^H\u0007J&\u0010±\u0001\u001a\u00020(2\u0007\u0010²\u0001\u001a\u00020\u00042\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010*H\u0003J0\u0010±\u0001\u001a\u00020(2\u0007\u0010²\u0001\u001a\u00020\u00042\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010*2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0003J&\u0010³\u0001\u001a\u00020(2\u0007\u0010²\u0001\u001a\u00020\u00042\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010*H\u0003J\u0011\u0010´\u0001\u001a\u00020(2\u0006\u0010N\u001a\u00020\u0004H\u0007J\u001b\u0010µ\u0001\u001a\u00020(2\u0006\u0010N\u001a\u00020\u00042\b\u00104\u001a\u0004\u0018\u000105H\u0007J\u001c\u0010¶\u0001\u001a\u00020(2\u0007\u0010·\u0001\u001a\u00020\u00042\b\u00104\u001a\u0004\u0018\u000105H\u0007J\u001b\u0010¶\u0001\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020.H\u0007J\t\u0010¸\u0001\u001a\u00020(H\u0007J\u0011\u0010¸\u0001\u001a\u00020(2\u0006\u00106\u001a\u00020.H\u0007J%\u0010¹\u0001\u001a\u00020(2\u0007\u0010º\u0001\u001a\u00020&2\u0007\u0010»\u0001\u001a\u00020&2\b\u00104\u001a\u0004\u0018\u000105H\u0007J\u0013\u0010¼\u0001\u001a\u00020(2\b\u0010\u0088\u0001\u001a\u00030½\u0001H\u0007J\u0011\u0010¾\u0001\u001a\u00020(2\u0006\u0010N\u001a\u00020\u0004H\u0007J\u001b\u0010¿\u0001\u001a\u00020(2\u0006\u0010N\u001a\u00020\u00042\b\u00104\u001a\u0004\u0018\u000105H\u0007J\t\u0010À\u0001\u001a\u00020(H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082T¢\u0006\u0002\n\u0000¨\u0006Á\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/utils/LinkSlardarMonitor;", "", "()V", "COMMON_PARAMS_EVENT_SUB_KEY", "", "COMMON_PARAMS_LINK_TYPE", "COMMON_PARAMS_ROLE", "COMMON_PARAMS_SCENE", "COMMON_PARAMS_SELF_ID", "PARAMS_KEY_CHECK_LINK_PERMISSION_CHECK_TYPE", "PARAMS_KEY_CHECK_LINK_PERMISSION_OPERATE_TYPE", "PARAMS_KEY_DURATION", "PARAMS_KEY_EMOJI_ID", "PARAMS_KEY_ERROR_CODE", "PARAMS_KEY_ERROR_MSG", "PARAMS_KEY_EVENT_NAME", "PARAMS_KEY_FAIL_STAGE", "PARAMS_KEY_FAN_TICKET", "PARAMS_KEY_FROM_USER_ID", "PARAMS_KEY_IMAGE_MODEL", "PARAMS_KEY_IS_RANDOM_EMOJI", "PARAMS_KEY_IS_RANDOM_RESULT", "PARAMS_KEY_LAYOUT", "PARAMS_KEY_LIST_SIZE", "PARAMS_KEY_MSG_CONTENT", "PARAMS_KEY_MSG_EXTRA", "PARAMS_KEY_MSG_ID", "PARAMS_KEY_MSG_TYPE", "PARAMS_KEY_MUTE_STATUS", "PARAMS_KEY_REASON", "PARAMS_KEY_REPLY_TYPE", "PARAMS_KEY_REQ_FROM", "PARAMS_KEY_TARGET_LINK_TYPE", "PARAMS_KEY_TARGET_USER_ID", "SERVICE_EMOJI_IMAGE_LOAD_STATUS", "START_STAGE_INIT", "START_STAGE_TURN_ON", "UNKNOWN_ERROR_CODE", "", "addCommonParams", "", "extra", "", "anchorContinueRoomLinkmic", "anchorOrAdminReceiveReplyMessage", "msgId", "", "replyType", "anchorReceiveAdminAgreeMessage", "anchorReceiveAutoJoinMessage", "fromUserId", "cancelApplyFailed", "throwable", "", "duration", "reqFrom", "cancelApplySuccess", "fetchDynamicEmojiListFailed", "fetchDynamicEmojiListSuccess", "listSize", "finishLinkMicFailed", "finishLinkMicSuccess", "guestApply", "silenceStatus", "linkType", "position", "applySource", "applyType", "fromSource", "guestApplyFailed", "guestReceiveInvitedMsg", "guestReceiveKickOutMsg", "guestReceivePermitMsg", "rtcExtInfo", "guestReply", "invitorUserId", "guestReplyFailed", "inviteAudience", "targetId", "inviteAudienceFailed", "joinChannelFailed", "joinChannelSuccess", "kickOutAudienceFailed", "kickOutAudienceSuccess", "kickOutWhenRtcUserLost", "leaveChannelFailed", "isRtcError", "", "(Ljava/lang/Throwable;JLjava/lang/String;Ljava/lang/Boolean;)V", "leaveChannelSuccess", "liveCoreUpdateExtInfo", "liveCoreExtInfo", "loadEmojiImageFailed", "emoji", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "isRandomResult", "loadEmojiImageSuccess", "logAudienceLinkSetting", "setting", "isAnchor", "logAudienceLinkSettingMsg", "logOnlineListRequest", "infoList", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "isAttach", "logWaitingListRequest", "totalCount", "isPanelFetch", "onReceiveLinkedListChangeMsg", "msgContent", "(JLjava/lang/String;Ljava/lang/Integer;)V", "onReceiveLinkerEnterMsg", "userId", "enterExtra", "fanTicket", "errorMsg", "isSelf", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/Integer;Z)V", "onReceiveLinkerLeaveMsg", "justLog", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)V", "onReceiveLinkerUpdateMsg", "status", "(JLjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V", "onReceiveLinkerUpdateMsgError", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Z)V", "onlineListDiffWithLocalState", "localLinkState", "paramsExceptionInfo", "permitAudience", "permitAudienceFailed", "reportDynamicEmojiSwitch", "reportOtherThreadInvocation", "operation", "traceStr", "restoreVideoInteract", "rtcEndFailed", "code", "message", "dataHolder", "Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "rtcEndSuccess", "stopTs", "rtcError", "rtcFirstAudioFrame", "linkmicId", "startTs", "rtcFirstVideoFrame", "rtcMuteAllRemote", "switchAudio", "reason", "rtcMuteAllRemoteAudio", "mute", "rtcMuteAllRemoteVideo", "rtcMuteLocal", "rtcMuteLocalVideo", "rtcRemoteMuteAudio", "(Ljava/lang/String;Lcom/bytedance/android/live/linkpk/ILinkDataHolder;Ljava/lang/Boolean;)V", "rtcRemoteMuteVideo", "rtcStart", "rtcStartFailed", "rtcStartSuccess", "isForeground", "rtcStop", "rtcStopTimeOut", "rtcSwitchAudio", "rtcTimeOut", "rtcUnMuteLocalVideo", "rtcUpdateExtInfo", "rtcUserJoin", "rtcUserLeave", "sendDynamicEmojiFailed", "sendDynamicEmojiSuccess", "messageId", "sendMonitor", "eventName", "sendOtherMonitor", "silenceAudience", "silenceAudienceFailed", "startLinkMicFailed", "failStage", "startLinkMicSuccess", "switchSceneFailed", "fromScene", "toScene", "talkRoomAdminOperationException", "Lcom/bytedance/android/live/liveinteract/plantform/utils/TalkRoomOperate;", "unSilenceAudience", "unSilenceAudienceFailed", "updateDynamicEmojiSwitch", "liveinteract-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.g.g */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LinkSlardarMonitor {
    public static final LinkSlardarMonitor a = new LinkSlardarMonitor();

    @JvmStatic
    public static final void b(a aVar, long j) {
        a((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"), j, false, 4, (Object) null);
    }

    @JvmStatic
    public static final void e(a aVar) {
        a((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"), 0L, 2, (Object) null);
    }

    private LinkSlardarMonitor() {
    }

    @JvmStatic
    private static final void a(String str, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        b((Map<String, Object>) map2);
        c.a(str, map2, (a) ZeusTransformUtils.preCheckCast(d.h(), a.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    private static final void b(Map<String, Object> map) {
        String str;
        String str2;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        IInteractService iInteractService = (IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite");
        if (iInteractService != null) {
            int linkMode = iInteractService.getLinkMode();
            if (linkMode == 0) {
                str2 = "none";
            } else if (linkMode == 2) {
                str2 = "video_audience";
            } else if (linkMode == 4) {
                str2 = "cross_room";
            } else if (linkMode == 8) {
                str2 = "audio_talk";
            } else if (linkMode == 32) {
                str2 = "video_talk";
            } else if (linkMode != 64) {
                str2 = "other:" + iInteractService.getLinkMode();
            } else {
                str2 = "multi_anchor";
            }
            map2.put("link_type", str2);
        }
        String b = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        IService a2 = e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom == null || (str = currentRoom.getOwnerUserId()) == null) {
            str = "";
        }
        map2.put("role", l.a(b, str) ? "anchor" : ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h() ? "talkRoomAdmin" : ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().g() ? "admin" : "guest");
        l.b(b, "currentUserId");
        map2.put("self_id", b);
    }

    @JvmStatic
    public static final void a(TalkRoomOperate talkRoomOperate) {
        l.d(talkRoomOperate, "operation");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("operation", talkRoomOperate.getG());
        map.put("talk_room_admin_enable", false);
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = b.ev;
        l.b(cVar, "LivePluginProperties.LIN…MIC_SUPPORT_ADMIN_OPERATE");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.LIN…PPORT_ADMIN_OPERATE.value");
        map.put("video_talk_admin_support", value);
        com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = b.ev;
        l.b(cVar2, "LivePluginProperties.LIN…MIC_SUPPORT_ADMIN_OPERATE");
        Boolean value2 = cVar2.getValue();
        l.b(value2, "LivePluginProperties.LIN…PPORT_ADMIN_OPERATE.value");
        map.put("audio_talk_admin_support", value2);
        com.bytedance.android.livesdk.ao.c<Boolean> cVar3 = b.ev;
        l.b(cVar3, "LivePluginProperties.LIN…MIC_SUPPORT_ADMIN_OPERATE");
        Boolean value3 = cVar3.getValue();
        l.b(value3, "LivePluginProperties.LIN…PPORT_ADMIN_OPERATE.value");
        map.put("intimate_chat_admin_support", value3);
        a("talk_room_admin_operate_exception", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(long j) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("msg_id", Long.valueOf(j));
        a("anchor_receive_admin_agree_msg", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(String str, long j) {
        l.d(str, "fromUserId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("msg_id", Long.valueOf(j));
        map.put("from_user_id", str);
        a("anchor_receive_auto_join_msg", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(long j, int i) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("msg_id", Long.valueOf(j));
        map.put("reply_type", Integer.valueOf(i));
        a("anchor_receive_reply_msg", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(String str) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        a("invite_audience_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(String str, Throwable th) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        a(th, (Map<String, Object>) map);
        a("invite_audience_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void b(String str) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        a("permit_audience_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void b(String str, Throwable th) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        a(th, (Map<String, Object>) map);
        a("permit_audience_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void c(String str) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        a("silence_audience_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void c(String str, Throwable th) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        a(th, (Map<String, Object>) map);
        a("silence_audience_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void d(String str) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str.toString());
        a("unsilence_audience_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void d(String str, Throwable th) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        a(th, (Map<String, Object>) map);
        a("unsilence_audience_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void e(String str) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        a("kickout_audience_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void e(String str, Throwable th) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        a(th, (Map<String, Object>) map);
        a("kickout_audience_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(long j, String str) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("msg_id", Long.valueOf(j));
        if (str != null) {
            map.put("from_user_id", str);
        }
        a("guest_receive_invite_msg", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void b(long j) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("msg_id", Long.valueOf(j));
        a("guest_receive_permit_msg", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void c(long j) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("msg_id", Long.valueOf(j));
        a("guest_receive_kickout_msg", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a() {
        a("guest_apply_success", (Map<String, Object>) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final void a(Throwable th) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        a(th, (Map<String, Object>) map);
        a("guest_apply_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(String str, int i) {
        String str2;
        l.d(str, "invitorUserId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("invitor_user_id", str);
        if (i == dq.Agree.ordinal()) {
            str2 = "agree";
        } else {
            str2 = i == dq.Reject.ordinal() ? "reject" : "none";
        }
        map.put("reply_type", str2);
        a("guest_reply_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(String str, int i, Throwable th) {
        String str2;
        l.d(str, "invitorUserId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("invitor_user_id", str);
        if (i == dq.Agree.ordinal()) {
            str2 = "agree";
        } else {
            str2 = i == dq.Reject.ordinal() ? "reject" : "none";
        }
        map.put("reply_type", str2);
        a(th, (Map<String, Object>) map);
        a("guest_reply_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void b() {
        a("join_channel_success", (Map<String, Object>) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final void b(Throwable th) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        a(th, (Map<String, Object>) map);
        a("join_channel_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void c() {
        a("leave_channel_success", (Map<String, Object>) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final void c(Throwable th) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        a(th, (Map<String, Object>) map);
        a("leave_channel_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(Throwable th, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "extra");
        if (th != null) {
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
                map2.put("error_code", Integer.valueOf(((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b()));
                String a2 = ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).a();
                if (a2 == null) {
                    a2 = "error msg is null!";
                }
                map2.put("error_msg", a2);
                return;
            }
            map2.put("error_code", -1);
            map2.put("error_msg", th.toString());
        }
    }

    @JvmStatic
    public static final void d() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("interact_emoji_enable", true);
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = b.ew;
        l.b(cVar, "LivePluginProperties.VID…ALK_SUPPORT_DYNAMIC_EMOJI");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.VID…PPORT_DYNAMIC_EMOJI.value");
        map.put("video_talk_support", value);
        com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = b.ex;
        l.b(cVar2, "LivePluginProperties.AUD…HAT_SUPPORT_DYNAMIC_EMOJI");
        Boolean value2 = cVar2.getValue();
        l.b(value2, "LivePluginProperties.AUD…PPORT_DYNAMIC_EMOJI.value");
        map.put("audio_talk_support", value2);
        a("update_dynamic_emoji_switch", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void d(Throwable th) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        a(th, (Map<String, Object>) map);
        a("fetch_emoji_list_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(long j, TalkRoomDynamicEmoji talkRoomDynamicEmoji) {
        l.d(talkRoomDynamicEmoji, "emoji");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("msg_id", Long.valueOf(j));
        map.put("emoji_id", Long.valueOf(talkRoomDynamicEmoji.emojiId));
        map.put("is_random_emoji", Boolean.valueOf(talkRoomDynamicEmoji.isRandomEmoji));
        a("send_emoji_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void e(Throwable th) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        a(th, (Map<String, Object>) map);
        a("send_emoji_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void b(String str, int i) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        map.put("local_link_state", i != 1 ? i != 2 ? "idle" : "online" : "waiting");
        a("online_list_diff_with_local_state", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void b(String str, long j) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        map.put("duration", Long.valueOf(j));
        a("permit_audience_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(String str, Throwable th, long j) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        map.put("duration", Long.valueOf(j));
        a(th, (Map<String, Object>) map);
        a("permit_audience_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void c(String str, long j) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        map.put("duration", Long.valueOf(j));
        a("invite_audience_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void b(String str, Throwable th, long j) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        map.put("duration", Long.valueOf(j));
        a(th, (Map<String, Object>) map);
        a("invite_audience_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void d(long j) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("duration", Long.valueOf(j));
        a("join_channel_success", (Map<String, Object>) map);
        e();
    }

    @JvmStatic
    public static final void a(Throwable th, long j) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        a(th, (Map<String, Object>) map);
        map.put("duration", Long.valueOf(j));
        a("join_channel_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void e() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        l.b(LiveSettingKeys.LIVE_INTERACT_EMOJI_DISABLE, "LiveSettingKeys.LIVE_INTERACT_EMOJI_DISABLE");
        map.put("interact_emoji_enable", Boolean.valueOf(!((Boolean) ZeusTransformUtils.preCheckCast(r1.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()));
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = b.ew;
        l.b(cVar, "LivePluginProperties.VID…ALK_SUPPORT_DYNAMIC_EMOJI");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.VID…PPORT_DYNAMIC_EMOJI.value");
        map.put("video_talk_support", value);
        com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = b.ex;
        l.b(cVar2, "LivePluginProperties.AUD…HAT_SUPPORT_DYNAMIC_EMOJI");
        Boolean value2 = cVar2.getValue();
        l.b(value2, "LivePluginProperties.AUD…PPORT_DYNAMIC_EMOJI.value");
        map.put("audio_talk_support", value2);
        b("update_dynamic_emoji_switch", (Map<String, Object>) map);
    }

    @JvmStatic
    private static final void b(String str, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        b((Map<String, Object>) map2);
        c.c(str, map2, (a) ZeusTransformUtils.preCheckCast(d.h(), a.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final void e(long j) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("duration", Long.valueOf(j));
        a("finish_link_mic_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void b(Throwable th, long j) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        a(th, (Map<String, Object>) map);
        map.put("duration", Long.valueOf(j));
        a("finish_link_mic_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void b(long j, String str) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("msg_id", Long.valueOf(j));
        map.put("rtc_ext_info", str != null ? str : "null");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            a("guest_receive_permit_msg_error", (Map<String, Object>) map);
        } else {
            a("guest_receive_permit_msg", (Map<String, Object>) map);
        }
    }

    @JvmStatic
    public static final void a(long j, int i, int i2, int i3, int i4, int i5, String str) {
        l.d(str, "fromSource");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("silence_stats", Integer.valueOf(i));
        map.put("duration", Long.valueOf(j));
        map.put("link_type", Integer.valueOf(i2));
        map.put("position", Integer.valueOf(i3));
        map.put("apply_source", Integer.valueOf(i4));
        map.put("apply_type", Integer.valueOf(i5));
        map.put("apply_from_source", str);
        a("guest_apply_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void c(Throwable th, long j) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        a(th, (Map<String, Object>) map);
        map.put("duration", Long.valueOf(j));
        a("guest_apply_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(String str, int i, long j) {
        String str2;
        l.d(str, "invitorUserId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("invitor_user_id", str);
        if (i == dq.Agree.ordinal()) {
            str2 = "agree";
        } else {
            str2 = i == dq.Reject.ordinal() ? "reject" : "none";
        }
        map.put("reply_type", str2);
        map.put("duration", Long.valueOf(j));
        a("guest_reply_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(String str, int i, Throwable th, long j) {
        String str2;
        l.d(str, "invitorUserId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("invitor_user_id", str);
        if (i == dq.Agree.ordinal()) {
            str2 = "agree";
        } else {
            str2 = i == dq.Reject.ordinal() ? "reject" : "none";
        }
        map.put("reply_type", str2);
        map.put("duration", Long.valueOf(j));
        a(th, (Map<String, Object>) map);
        a("guest_reply_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void c(long j, String str) {
        l.d(str, "reqFrom");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("duration", Long.valueOf(j));
        map.put("req_from", str);
        a("leave_channel_success", (Map<String, Object>) map);
    }

    public static /* synthetic */ void a(Throwable th, long j, String str, Boolean bool, int i, Object obj) {
        if ((i & 8) != 0) {
            bool = false;
        }
        a(th, j, str, bool);
    }

    @JvmStatic
    public static final void a(Throwable th, long j, String str, Boolean bool) {
        l.d(str, "reqFrom");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        a(th, (Map<String, Object>) map);
        map.put("duration", Long.valueOf(j));
        map.put("req_from", str);
        if (l.a(bool, true)) {
            map.put("is_rtc_error", bool);
        }
        a("leave_channel_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void d(long j, String str) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("duration", Long.valueOf(j));
        if (str != null) {
            map.put("req_from", str);
        }
        a("cancel_apply_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(Throwable th, long j, String str) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("duration", Long.valueOf(j));
        if (str != null) {
            map.put("req_from", str);
        }
        a(th, (Map<String, Object>) map);
        a("cancel_apply_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(long j, String str, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_code", Long.valueOf(j));
        if (str != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_msg", str);
        }
        b((Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        c.a("rtc_turn_on_failed", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2);
    }

    @JvmStatic
    public static final void a(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        if (ZeusTransformUtils.instanceOf(aVar2, d.class)) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.liveinteract.api.a.a.a a2 = com.bytedance.android.live.liveinteract.api.a.a.a.a();
            map.put("link_mode", Integer.valueOf(a2 != null ? a2.g : 0));
        }
        a("rtc_turn_on", (Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2);
    }

    @JvmStatic
    public static final void b(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        b((Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        c.a("rtc_start_time_out", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2);
    }

    @JvmStatic
    private static final void a(String str, Map<String, Object> map, a aVar) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        b((Map<String, Object>) map2);
        c.a(str, map2, aVar2);
    }

    @JvmStatic
    public static final void f(String str) {
        l.d(str, "liveCoreExtInfo");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("ext_info", str);
        a("livecore_update_ext_info", (Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final void g(String str) {
        l.d(str, "rtcExtInfo");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("ext_info", str);
        a("rtc_update_ext_info", (Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final void c(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        a("rtc_turn_off", (Map<String, Object>) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), aVar2);
    }

    @JvmStatic
    public static final void a(a aVar, boolean z, String str) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        l.d(str, "reason");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("switch", Boolean.valueOf(z));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("reason", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_code", Integer.valueOf(z ? 1 : 2));
        a("rtc_switch_audio", (Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2);
    }

    @JvmStatic
    public static final void d(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        b((Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        c.a("rtc_stop_time_out", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2);
    }

    @JvmStatic
    public static final void b(long j, String str, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_code", Long.valueOf(j));
        if (str != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_msg", str);
        }
        b((Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        c.a("rtc_turn_off_failed", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2);
    }

    @JvmStatic
    public static final void c(long j, String str, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_code", Long.valueOf(j));
        if (str != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_msg", str);
        }
        b((Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        c.a("rtc_on_error", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2);
    }

    @JvmStatic
    public static final void a(String str, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(str, "linkmicId");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_linkmic_id", str);
        b((Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        c.b("rtc_user_leave", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2);
    }

    @JvmStatic
    public static final void a(String str, a aVar, long j) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(str, "linkmicId");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_linkmic_id", str);
        b((Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        if (j > 0) {
            c.a("rtc_first_frame", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2, System.currentTimeMillis() - j);
        } else {
            c.a("rtc_first_frame", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2, false);
        }
    }

    @JvmStatic
    public static final void b(String str, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(str, "linkmicId");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_linkmic_id", str);
        b((Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        c.a("rtc_user_join", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2, false);
    }

    public static /* synthetic */ void a(a aVar, long j, int i, Object obj) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if ((i & 2) != 0) {
            j = 0;
        }
        a(aVar2, j);
    }

    @JvmStatic
    public static final void a(a aVar, long j) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        b((Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        if (j > 0) {
            long currentTimeMillis = System.currentTimeMillis() - j;
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("duration", Long.valueOf(currentTimeMillis));
            c.a("rtc_turn_off_success", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2, currentTimeMillis);
            return;
        }
        c.a("rtc_turn_off_success", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2, false);
    }

    public static /* synthetic */ void a(a aVar, long j, boolean z, int i, Object obj) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            z = false;
        }
        a(aVar2, j, z);
    }

    @JvmStatic
    public static final void a(a aVar, long j, boolean z) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_background", Boolean.valueOf(!z));
        b((Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        if (j > 0) {
            long currentTimeMillis = System.currentTimeMillis() - j;
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("duration", Long.valueOf(currentTimeMillis));
            c.a("rtc_turn_on_success", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2, currentTimeMillis);
            return;
        }
        c.a("rtc_turn_on_success", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2, false);
    }

    @JvmStatic
    public static final void b(a aVar, boolean z, String str) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        l.d(str, "reason");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("switch", Boolean.valueOf(z));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_code", Integer.valueOf(z ? 1 : 2));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("reason", str);
        b((Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        a("rtc_mute_allremote", (Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2);
    }

    @JvmStatic
    public static final void a(String str, a aVar, Boolean bool) {
        String str2;
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(str, "linkmicId");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_linkmic_id", str);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (bool == null || (str2 = String.valueOf(bool.booleanValue())) == null) {
            str2 = "";
        }
        map.put("mute", str2);
        b((Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        c.a("rtc_remote_mute_video", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2);
    }

    @JvmStatic
    public static final void b(String str, a aVar, Boolean bool) {
        String str2;
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(str, "linkmicId");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_linkmic_id", str);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (bool == null || (str2 = String.valueOf(bool.booleanValue())) == null) {
            str2 = "";
        }
        map.put("mute", str2);
        b((Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        c.a("rtc_remote_mute_audio", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2);
    }

    @JvmStatic
    public static final void b(String str, a aVar, long j) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(str, "linkmicId");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_linkmic_id", str);
        if (j > 0) {
            c.a("rtc_first_audio_frame", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2, System.currentTimeMillis() - j);
        } else {
            c.a("rtc_first_audio_frame", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2, false);
        }
    }

    @JvmStatic
    public static final void a(a aVar, boolean z) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("switch", Boolean.valueOf(z));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_code", Integer.valueOf(z ? 1 : 2));
        a("rtc_mute_local_video", (Map<String, Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2);
    }

    public static /* synthetic */ void a(long j, String str, String str2, String str3, long j2, String str4, Integer num, boolean z, int i, Object obj) {
        a(j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str2, (i & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str3, (i & 16) != 0 ? 0L : j2, (i & 32) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str4, (i & 64) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : num, (i & 128) != 0 ? false : z);
    }

    @JvmStatic
    public static final void a(long j, String str, String str2, String str3, long j2, String str4, Integer num, boolean z) {
        l.d(str, "userId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("msg_id", Long.valueOf(j));
        map.put("target_user_id", str);
        map.put(DiffCallBack.PAYLOAD_KEY_FAN_TICKET, Long.valueOf(j2));
        if (str2 != null) {
            map.put("msg_content", str2);
        }
        if (str3 != null) {
            map.put("msg_extra", str3);
        }
        if (num != null) {
            map.put("list_size", Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue()));
        }
        if (str4 != null) {
            map.put("error_msg", str4);
            a("linker_enter_msg_error", (Map<String, Object>) map);
        } else {
            if (z) {
                a("linker_enter_msg", (Map<String, Object>) map);
                return;
            }
            map.put("event_name", "linker_enter_msg");
            b((Map<String, Object>) map);
            j.b().a("ttlive_link", map);
        }
    }

    public static /* synthetic */ void a(long j, String str, String str2, String str3, Integer num, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            num = (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite");
        }
        a(j, str4, str5, str6, num, (i & 32) != 0 ? false : z);
    }

    @JvmStatic
    public static final void a(long j, String str, String str2, String str3, Integer num, boolean z) {
        l.d(str, "userId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("msg_id", Long.valueOf(j));
        map.put("target_user_id", str);
        if (str2 != null) {
            map.put("msg_content", str2);
        }
        if (num != null) {
            map.put("list_size", Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue()));
        }
        if (str3 != null) {
            map.put("error_msg", str3);
            if (z) {
                map.put("event_name", "linker_leave_msg");
                b((Map<String, Object>) map);
                j.b().a("ttlive_link", map);
                return;
            }
            a("linker_leave_msg_error", (Map<String, Object>) map);
            return;
        }
        map.put("event_name", "linker_leave_msg");
        b((Map<String, Object>) map);
        j.b().a("ttlive_link", map);
    }

    public static /* synthetic */ void a(long j, String str, String str2, String str3, int i, Integer num, boolean z, int i2, Object obj) {
        a(j, (i2 & 2) != 0 ? "" : str, str2, (i2 & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str3, (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : num, (i2 & 64) != 0 ? false : z);
    }

    @JvmStatic
    public static final void a(long j, String str, String str2, String str3, int i, Integer num, boolean z) {
        l.d(str, "userId");
        l.d(str2, "errorMsg");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("msg_id", Long.valueOf(j));
        map.put("target_user_id", str);
        map.put("mute_status", Integer.valueOf(i));
        if (str3 != null) {
            map.put("msg_content", str3);
        }
        if (num != null) {
            map.put("list_size", Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue()));
        }
        map.put("error_msg", str2);
        if (z) {
            b((Map<String, Object>) map);
            map.put("event_name", "linker_update_msg_error");
            j.b().a("ttlive_link", map);
            return;
        }
        a("linker_update_msg_error", (Map<String, Object>) map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    public final void a(long j, String str, Integer num) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("event_name", "linked_list_change_msg");
        map.put("msg_id", Long.valueOf(j));
        if (str == null) {
            str = "null";
        }
        map.put("msg_content", str);
        Integer num2 = num;
        if (num == null) {
            num2 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        map.put("list_size", num2);
        b((Map<String, Object>) map);
        j.b().a("ttlive_link", map);
    }

    @JvmStatic
    public static final void a(long j, String str, int i, String str2, Integer num) {
        l.d(str, "userId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("event_name", "linker_update_msg");
        map.put("msg_id", Long.valueOf(j));
        map.put("target_user_id", str);
        map.put("mute_status", Integer.valueOf(i));
        if (str2 != null) {
            map.put("msg_content", str2);
        }
        if (num != null) {
            map.put("list_size", Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue()));
        }
        b((Map<String, Object>) map);
        j.b().a("ttlive_link", map);
    }

    @JvmStatic
    public static final void a(int i, boolean z, boolean z2) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        b((Map<String, Object>) map);
        map.put("is_attach", Boolean.valueOf(z));
        map.put("is_panel_fetch", Boolean.valueOf(z2));
        map.put("list_size", Integer.valueOf(i));
        map.put("event_name", "waiting_list_request");
        j.b().a("ttlive_link", map);
    }

    @JvmStatic
    public static final void a(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list, boolean z) {
        User a2;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        b((Map<String, Object>) map);
        map.put("list_size", Integer.valueOf(list2 != null ? list2.size() : -1));
        map.put("is_attach", Boolean.valueOf(z));
        StringBuilder sb = new StringBuilder();
        if (list2 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                sb.append("[");
                sb.append("uid=");
                String str = null;
                sb.append((dVar == null || (a2 = dVar.a()) == null) ? null : a2.getId());
                sb.append(", ");
                sb.append("pos=");
                sb.append(dVar != null ? Integer.valueOf(dVar.c) : null);
                sb.append(", ");
                sb.append("role=");
                sb.append(dVar != null ? Integer.valueOf(dVar.h()) : null);
                sb.append(", ");
                sb.append("silence=");
                sb.append(dVar != null ? Integer.valueOf(dVar.d) : null);
                sb.append(", ");
                sb.append("linkId=");
                if (dVar != null) {
                    str = dVar.d();
                }
                sb.append(str);
                sb.append(", ");
                sb.append("] ");
            }
        }
        sb.append("}");
        String sb2 = sb.toString();
        l.b(sb2, "builder.toString()");
        map.put("msg_content", sb2);
        map.put("event_name", "online_list_request");
        j.b().a("ttlive_link", map);
    }

    @JvmStatic
    public static final void h(String str) {
        l.d(str, "targetId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("target_user_id", str);
        a("kickout_when_rtc_user_lost", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(int i, int i2, Throwable th) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        a(th, (Map<String, Object>) map);
        map.put("from_scene", Integer.valueOf(i));
        map.put("to_scene", Integer.valueOf(i2));
        a("switch_scene_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(String str, String str2) {
        l.d(str, "operation");
        l.d(str2, "traceStr");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("operation", str);
        map.put("trace", str2);
        b("other_thread_invocation", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void a(Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "extra");
        a("anchor_continue_room_linkmic", (Map<String, Object>) map2);
    }

    @JvmStatic
    public static final void a(String str, boolean z) {
        l.d(str, "setting");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        b((Map<String, Object>) map);
        map.put("setting", str);
        if (z) {
            a("audience_link_settings", (Map<String, Object>) map);
        } else {
            map.put("event_name", "audience_link_settings");
            j.b().a("ttlive_link", map);
        }
    }

    @JvmStatic
    public static final void i(String str) {
        l.d(str, "setting");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        b((Map<String, Object>) map);
        map.put("setting_notify", str);
        map.put("event_name", "audience_link_setting_msg");
        j.b().a("ttlive_link", map);
    }

    @JvmStatic
    public static final void f(long j) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("duration", Long.valueOf(j));
        a("start_link_mic_success", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void d(Throwable th, long j) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("duration", Long.valueOf(j));
        a(th, (Map<String, Object>) map);
        a("start_link_mic_failed", (Map<String, Object>) map);
    }

    @JvmStatic
    public static final void f() {
        a("restore_video_interact", (Map<String, Object>) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite"));
    }
}
