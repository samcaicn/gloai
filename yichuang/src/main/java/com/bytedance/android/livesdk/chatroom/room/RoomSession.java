package com.bytedance.android.livesdk.chatroom.room;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.player.IHostLivePlayerOptions;
import com.bytedance.android.livesdk.chatroom.AutoPageChangeManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.detail.g;
import com.bytedance.android.livesdk.chatroom.detail.h;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.player.room.LiveRoomPlayer;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: RoomSession.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u009f\u0002BS\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\b\u0010\u0098\u0002\u001a\u00030\u0099\u0002J\n\u0010\u009a\u0002\u001a\u0005\u0018\u00010Í\u0001J\b\u0010\u009b\u0002\u001a\u00030\u0099\u0002J\u0014\u0010\u009c\u0002\u001a\u00030\u0099\u00022\b\u0010Ú\u0001\u001a\u00030Ù\u0001H\u0002J\u0012\u0010\u009d\u0002\u001a\u00020\u00192\t\u0010\u009e\u0002\u001a\u0004\u0018\u00010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR(\u0010!\u001a\u0010\u0012\f\u0012\n #*\u0004\u0018\u00010\n0\n0\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001b\"\u0004\b*\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u000203X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010/\"\u0004\b>\u00101R\"\u0010?\u001a\n #*\u0004\u0018\u00010\n0\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010/\"\u0004\bA\u00101R\"\u0010B\u001a\n #*\u0004\u0018\u00010\n0\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010/\"\u0004\bD\u00101R\u001a\u0010E\u001a\u00020FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001c\u0010K\u001a\u0004\u0018\u00010LX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u001a\u0010Q\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u001b\"\u0004\bS\u0010\u001dR\u001a\u0010T\u001a\u00020UX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001a\u0010Z\u001a\u00020UX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010W\"\u0004\b\\\u0010YR\u001a\u0010]\u001a\u00020^X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001a\u0010c\u001a\u00020^X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010`\"\u0004\be\u0010bR\u001a\u0010f\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010\u001b\"\u0004\bh\u0010\u001dR\u001a\u0010i\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010\u001b\"\u0004\bk\u0010\u001dR\u001a\u0010l\u001a\u00020mX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010v\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010w0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u001a\u0010|\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010\u001b\"\u0004\b~\u0010\u001dR\u001c\u0010\u007f\u001a\u00020\u0019X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010\u001b\"\u0005\b\u0081\u0001\u0010\u001dR\u001d\u0010\u0082\u0001\u001a\u00020\u0019X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u001b\"\u0005\b\u0084\u0001\u0010\u001dR\u001d\u0010\u0085\u0001\u001a\u00020\u0019X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010\u001b\"\u0005\b\u0087\u0001\u0010\u001dR\u001d\u0010\u0088\u0001\u001a\u00020\u0019X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010\u001b\"\u0005\b\u008a\u0001\u0010\u001dR\u001d\u0010\u008b\u0001\u001a\u00020\u0019X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010\u001b\"\u0005\b\u008d\u0001\u0010\u001dR\u001d\u0010\u008e\u0001\u001a\u00020\u0019X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010\u001b\"\u0005\b\u0090\u0001\u0010\u001dR\u001d\u0010\u0091\u0001\u001a\u00020\u0019X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010\u001b\"\u0005\b\u0092\u0001\u0010\u001dR\u001d\u0010\u0093\u0001\u001a\u00020\u0019X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0001\u0010\u001b\"\u0005\b\u0094\u0001\u0010\u001dR\u0013\u0010\u0095\u0001\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0096\u0001\u001a\u00020\u0019X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u001b\"\u0005\b\u0097\u0001\u0010\u001dR\u001d\u0010\u0098\u0001\u001a\u00020\u0019X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0001\u0010\u001b\"\u0005\b\u0099\u0001\u0010\u001dR\u001d\u0010\u009a\u0001\u001a\u00020\u0019X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0001\u0010\u001b\"\u0005\b\u009b\u0001\u0010\u001dR\u0016\u0010\u009c\u0001\u001a\u00020\nX\u0086D¢\u0006\t\n\u0000\u001a\u0005\b\u009d\u0001\u0010/R \u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R\"\u0010¢\u0001\u001a\u0005\u0018\u00010£\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R\u001d\u0010¨\u0001\u001a\u00020\u0019X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b©\u0001\u0010\u001b\"\u0005\bª\u0001\u0010\u001dR\u001d\u0010«\u0001\u001a\u00020\u0019X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¬\u0001\u0010\u001b\"\u0005\b\u00ad\u0001\u0010\u001dR\"\u0010®\u0001\u001a\u0005\u0018\u00010¯\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R\u001d\u0010´\u0001\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bµ\u0001\u0010/\"\u0005\b¶\u0001\u00101R \u0010·\u0001\u001a\u00030¸\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R\u0015\u0010½\u0001\u001a\u00030¾\u0001¢\u0006\n\n\u0000\u001a\u0006\b¿\u0001\u0010À\u0001R\u000f\u0010Á\u0001\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010Â\u0001\u001a\u0005\u0018\u00010Ã\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R\u0019\u0010È\u0001\u001a\u0004\u0018\u00010U¢\u0006\r\n\u0003\u0010Ë\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001R\u0012\u0010Ì\u0001\u001a\u0005\u0018\u00010Í\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010Î\u0001\u001a\u0005\u0018\u00010Ï\u00018F¢\u0006\b\u001a\u0006\bÐ\u0001\u0010Ñ\u0001R\u001d\u0010Ò\u0001\u001a\u00020UX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÓ\u0001\u0010W\"\u0005\bÔ\u0001\u0010YR\u001d\u0010Õ\u0001\u001a\u00020UX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÖ\u0001\u0010W\"\u0005\b×\u0001\u0010YR0\u0010Ú\u0001\u001a\u0005\u0018\u00010Ù\u00012\n\u0010Ø\u0001\u001a\u0005\u0018\u00010Ù\u0001@FX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R\u0014\u0010ß\u0001\u001a\u00020\u00068F¢\u0006\b\u001a\u0006\bà\u0001\u0010á\u0001R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\t\n\u0000\u001a\u0005\bâ\u0001\u0010yR\u001e\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0006\bå\u0001\u0010æ\u0001R\"\u0010ç\u0001\u001a\u0005\u0018\u00010Ã\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bè\u0001\u0010Å\u0001\"\u0006\bé\u0001\u0010Ç\u0001R\"\u0010ê\u0001\u001a\u0005\u0018\u00010Ã\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bë\u0001\u0010Å\u0001\"\u0006\bì\u0001\u0010Ç\u0001R\u001d\u0010í\u0001\u001a\u00020UX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bî\u0001\u0010W\"\u0005\bï\u0001\u0010YR%\u0010ð\u0001\u001a\n #*\u0004\u0018\u00010\n0\nX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bñ\u0001\u0010/\"\u0005\bò\u0001\u00101R%\u0010ó\u0001\u001a\n #*\u0004\u0018\u00010\n0\nX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bô\u0001\u0010/\"\u0005\bõ\u0001\u00101R\u0013\u0010ö\u0001\u001a\u00020\u0019¢\u0006\t\n\u0000\u001a\u0005\b÷\u0001\u0010\u001bR\u0013\u0010ø\u0001\u001a\u00020\u0019¢\u0006\t\n\u0000\u001a\u0005\bù\u0001\u0010\u001bR\u0013\u0010ú\u0001\u001a\u00020U¢\u0006\t\n\u0000\u001a\u0005\bû\u0001\u0010WR\"\u0010ü\u0001\u001a\u0005\u0018\u00010ý\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bþ\u0001\u0010ÿ\u0001\"\u0006\b\u0080\u0002\u0010\u0081\u0002R)\u0010\u0082\u0002\u001a\f #*\u0005\u0018\u00010\u0083\u00020\u0083\u0002X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002\"\u0006\b\u0086\u0002\u0010\u0087\u0002R\"\u0010\u0088\u0002\u001a\u0005\u0018\u00010\u0089\u0002X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008a\u0002\u0010\u008b\u0002\"\u0006\b\u008c\u0002\u0010\u008d\u0002R\u0016\u0010\u008e\u0002\u001a\u00020\u0019X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b\u008f\u0002\u0010\u001bR\u001c\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0002\u0010/\"\u0005\b\u0091\u0002\u00101R\"\u0010\u0092\u0002\u001a\u0005\u0018\u00010\u0093\u0002X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0094\u0002\u0010\u0095\u0002\"\u0006\b\u0096\u0002\u0010\u0097\u0002¨\u0006 \u0002"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "", "context", "Landroid/content/Context;", "roomContextProvider", "Lkotlin/Function0;", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "roomId", "", "userId", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "extra", "Landroid/os/Bundle;", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;JLjava/lang/String;Lcom/bytedance/ies/sdk/widgets/DataCenter;Landroid/arch/lifecycle/LifecycleOwner;Landroid/os/Bundle;)V", "autoPageChangeManager", "Lcom/bytedance/android/livesdk/chatroom/AutoPageChangeManager;", "getAutoPageChangeManager", "()Lcom/bytedance/android/livesdk/chatroom/AutoPageChangeManager;", "setAutoPageChangeManager", "(Lcom/bytedance/android/livesdk/chatroom/AutoPageChangeManager;)V", "autoStartWhenResume", "", "getAutoStartWhenResume", "()Z", "setAutoStartWhenResume", "(Z)V", "bgInitSucceed", "getBgInitSucceed", "setBgInitSucceed", "bgUrls", "", "kotlin.jvm.PlatformType", "getBgUrls", "()Ljava/util/List;", "setBgUrls", "(Ljava/util/List;)V", "canSwitchQuality", "getCanSwitchQuality", "setCanSwitchQuality", "getContext", "()Landroid/content/Context;", "curLiveQualityName", "getCurLiveQualityName", "()Ljava/lang/String;", "setCurLiveQualityName", "(Ljava/lang/String;)V", "curState", "Lcom/bytedance/android/livesdkapi/depend/live/LiveRoomState;", "getCurState", "()Lcom/bytedance/android/livesdkapi/depend/live/LiveRoomState;", "setCurState", "(Lcom/bytedance/android/livesdkapi/depend/live/LiveRoomState;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "defaultMultiPullStreamData", "getDefaultMultiPullStreamData$livesdk_release", "setDefaultMultiPullStreamData$livesdk_release", "defaultPullStreamUrl", "getDefaultPullStreamUrl$livesdk_release", "setDefaultPullStreamUrl$livesdk_release", "defaultResolution", "getDefaultResolution$livesdk_release", "setDefaultResolution$livesdk_release", "enterInfo", "Lcom/bytedance/android/livesdk/chatroom/room/RoomEnterInfo;", "getEnterInfo", "()Lcom/bytedance/android/livesdk/chatroom/room/RoomEnterInfo;", "setEnterInfo", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomEnterInfo;)V", "enterRoomController", "Lcom/bytedance/android/livesdk/chatroom/detail/EnterRoomController;", "getEnterRoomController", "()Lcom/bytedance/android/livesdk/chatroom/detail/EnterRoomController;", "setEnterRoomController", "(Lcom/bytedance/android/livesdk/chatroom/detail/EnterRoomController;)V", "enterSmooth", "getEnterSmooth", "setEnterSmooth", "enterSmoothCoverHeight", "", "getEnterSmoothCoverHeight", "()I", "setEnterSmoothCoverHeight", "(I)V", "enterSmoothCoverWidth", "getEnterSmoothCoverWidth", "setEnterSmoothCoverWidth", "enterSmoothScaleX", "", "getEnterSmoothScaleX", "()F", "setEnterSmoothScaleX", "(F)V", "enterSmoothScaleY", "getEnterSmoothScaleY", "setEnterSmoothScaleY", "enterSmoothTile", "getEnterSmoothTile", "setEnterSmoothTile", "enterSmoothWithBg", "getEnterSmoothWithBg", "setEnterSmoothWithBg", "eventHub", "Lcom/bytedance/android/livesdk/chatroom/room/LiveZygoteEventHub;", "getEventHub", "()Lcom/bytedance/android/livesdk/chatroom/room/LiveZygoteEventHub;", "setEventHub", "(Lcom/bytedance/android/livesdk/chatroom/room/LiveZygoteEventHub;)V", "getExtra", "()Landroid/os/Bundle;", "setExtra", "(Landroid/os/Bundle;)V", "getFragment", "Landroidx/fragment/app/Fragment;", "getGetFragment", "()Lkotlin/jvm/functions/Function0;", "setGetFragment", "(Lkotlin/jvm/functions/Function0;)V", "hasDefaultMultiStreamData", "getHasDefaultMultiStreamData", "setHasDefaultMultiStreamData", "hasRequestedChangeOrientation", "getHasRequestedChangeOrientation", "setHasRequestedChangeOrientation", "hasSharePlayer", "getHasSharePlayer", "setHasSharePlayer", "inEqualLinkMode", "getInEqualLinkMode", "setInEqualLinkMode", "inGameMode", "getInGameMode", "setInGameMode", "inMultiAnchorLinkMode", "getInMultiAnchorLinkMode", "setInMultiAnchorLinkMode", "inPkMode", "getInPkMode", "setInPkMode", "isMediaRoomEnding", "setMediaRoomEnding", "isPseudo", "setPseudo", "isRefresh", "isStopPlayerForNextRoomPrePullStream", "setStopPlayerForNextRoomPrePullStream", "isSwitchQualityLoading", "setSwitchQualityLoading", "isVideoHorizontal", "setVideoHorizontal", "labels", "getLabels", "getLifecycleOwner", "()Landroid/arch/lifecycle/LifecycleOwner;", "setLifecycleOwner", "(Landroid/arch/lifecycle/LifecycleOwner;)V", "liveAbnormalFinishDialog", "Lcom/bytedance/android/livesdk/widget/LiveDialog;", "getLiveAbnormalFinishDialog", "()Lcom/bytedance/android/livesdk/widget/LiveDialog;", "setLiveAbnormalFinishDialog", "(Lcom/bytedance/android/livesdk/widget/LiveDialog;)V", "liveIllegal", "getLiveIllegal", "setLiveIllegal", "livePaused", "getLivePaused", "setLivePaused", "liveRequest", "Lcom/bytedance/android/livesdkapi/roomplayer/LiveRequest;", "getLiveRequest", "()Lcom/bytedance/android/livesdkapi/roomplayer/LiveRequest;", "setLiveRequest", "(Lcom/bytedance/android/livesdkapi/roomplayer/LiveRequest;)V", "lowestQualityName", "getLowestQualityName", "setLowestQualityName", "mediaReplayListener", "Lcom/bytedance/android/livesdk/chatroom/room/MediaReplayListener;", "getMediaReplayListener", "()Lcom/bytedance/android/livesdk/chatroom/room/MediaReplayListener;", "setMediaReplayListener", "(Lcom/bytedance/android/livesdk/chatroom/room/MediaReplayListener;)V", "metrics", "Lcom/bytedance/android/livesdk/chatroom/room/LiveRoomMetrics;", "getMetrics", "()Lcom/bytedance/android/livesdk/chatroom/room/LiveRoomMetrics;", "needProcessPlayerOptions", "orientationSwitchStateFetcher", "Lcom/bytedance/android/livesdk/chatroom/detail/RoomStateFetcher;", "getOrientationSwitchStateFetcher", "()Lcom/bytedance/android/livesdk/chatroom/detail/RoomStateFetcher;", "setOrientationSwitchStateFetcher", "(Lcom/bytedance/android/livesdk/chatroom/detail/RoomStateFetcher;)V", "pkBarHeight", "getPkBarHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "playerClient", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "playerEventHub", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "getPlayerEventHub", "()Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "portraitVideoViewBottom", "getPortraitVideoViewBottom", "setPortraitVideoViewBottom", "portraitVideoViewMarginTop", "getPortraitVideoViewMarginTop", "setPortraitVideoViewMarginTop", "value", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "room", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "roomContext", "getRoomContext", "()Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "getRoomContextProvider", "getRoomId", "()J", "setRoomId", "(J)V", "roomPreloadFetcher", "getRoomPreloadFetcher", "setRoomPreloadFetcher", "roomStateFetcher", "getRoomStateFetcher", "setRoomStateFetcher", "screenOrientation", "getScreenOrientation", "setScreenOrientation", "sdkParams", "getSdkParams$livesdk_release", "setSdkParams$livesdk_release", "sharePullStreamData", "getSharePullStreamData$livesdk_release", "setSharePullStreamData$livesdk_release", "srAntiAlias", "getSrAntiAlias", "srEnabled", "getSrEnabled", "srStrength", "getSrStrength", "streamSrConfig", "Lcom/bytedance/android/livesdkapi/depend/model/live/StreamUrlExtra$SrConfig;", "getStreamSrConfig", "()Lcom/bytedance/android/livesdkapi/depend/model/live/StreamUrlExtra$SrConfig;", "setStreamSrConfig", "(Lcom/bytedance/android/livesdkapi/depend/model/live/StreamUrlExtra$SrConfig;)V", "streamType", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "getStreamType", "()Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "setStreamType", "(Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;)V", "streamUrl", "Lcom/bytedance/android/livesdkapi/depend/model/live/StreamUrl;", "getStreamUrl", "()Lcom/bytedance/android/livesdkapi/depend/model/live/StreamUrl;", "setStreamUrl", "(Lcom/bytedance/android/livesdkapi/depend/model/live/StreamUrl;)V", "transForPkBar", "getTransForPkBar", "getUserId", "setUserId", "userRoomFetcher", "Lcom/bytedance/android/livesdk/chatroom/detail/UserRoomFetcher;", "getUserRoomFetcher", "()Lcom/bytedance/android/livesdk/chatroom/detail/UserRoomFetcher;", "setUserRoomFetcher", "(Lcom/bytedance/android/livesdk/chatroom/detail/UserRoomFetcher;)V", "createPlayer", "", "getPlayerClient", "processHostPlayerResolution", "setDefaultResolution", "updateSavedInstance", "args", "Builder", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomSession {
    private boolean A;
    private boolean B;
    private String C;
    private String D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private int J;
    private int K;
    private boolean L;
    private boolean M;
    private float N;
    private float O;
    private boolean P;
    private String Q;
    private String R;
    private String S;
    private String T;
    private String U;
    private final boolean V;
    private final boolean W;
    private final int X;
    private StreamUrlExtra.SrConfig Y;
    private LiveMode Z;
    public boolean a;
    private com.bytedance.android.livesdk.chatroom.detail.b aa;
    private g ab;
    private h ac;
    private g ad;
    private AutoPageChangeManager ae;
    private Function0<? extends Fragment> af;
    private j ag;
    private ILivePlayerClient ah;
    private LiveRequest ai;
    private final Context aj;
    private final Function0<RoomContext> ak;
    private long al;
    private String am;
    private com.bytedance.ies.sdk.widgets.a an;
    private LifecycleOwner ao;
    private Bundle ap;
    private final boolean b;
    private final Integer c;
    private LiveRoomState d;
    private final String e;
    private RoomEnterInfo f;
    private boolean g;
    private MediaReplayListener h;
    private StreamUrl i;
    private LiveZygoteEventHub j;
    private final LiveRoomMetrics k;
    private boolean l;
    private Room m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private List<String> u;
    private boolean v;
    private int w;
    private boolean x;
    private int y;
    private int z;

    /* compiled from: RoomSession.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0 {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private RoomSession(android.content.Context r3, kotlin.jvm.functions.Function0<com.bytedance.android.livesdk.chatroom.RoomContext> r4, long r5, java.lang.String r7, com.bytedance.ies.sdk.widgets.a r8, androidx.lifecycle.LifecycleOwner r9, android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.RoomSession.<init>(android.content.Context, kotlin.jvm.functions.Function0, long, java.lang.String, com.bytedance.ies.sdk.widgets.a, androidx.lifecycle.LifecycleOwner, android.os.Bundle):void");
    }

    public /* synthetic */ RoomSession(Context context, Function0 function0, long j, String str, com.bytedance.ies.sdk.widgets.a aVar, LifecycleOwner lifecycleOwner, Bundle bundle, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"), j, str, aVar, (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"), bundle);
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getAj() {
        return this.aj;
    }

    /* renamed from: ai, reason: from getter */
    public final long getAl() {
        return this.al;
    }

    /* renamed from: aj, reason: from getter */
    public final String getAm() {
        return this.am;
    }

    /* renamed from: ak, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getAn() {
        return this.an;
    }

    /* renamed from: al, reason: from getter */
    public final LifecycleOwner getAo() {
        return this.ao;
    }

    /* renamed from: am, reason: from getter */
    public final Bundle getAp() {
        return this.ap;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getC() {
        return this.c;
    }

    public final void a(LiveRoomState liveRoomState) {
        l.d(liveRoomState, "<set-?>");
        this.d = liveRoomState;
    }

    /* renamed from: c, reason: from getter */
    public final LiveRoomState getD() {
        return this.d;
    }

    /* renamed from: d, reason: from getter */
    public final String getE() {
        return this.e;
    }

    public final void a(RoomEnterInfo roomEnterInfo) {
        l.d(roomEnterInfo, "<set-?>");
        this.f = roomEnterInfo;
    }

    /* renamed from: e, reason: from getter */
    public final RoomEnterInfo getF() {
        return this.f;
    }

    public final void a(boolean z) {
        this.g = z;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getG() {
        return this.g;
    }

    /* renamed from: g, reason: from getter */
    public final MediaReplayListener getH() {
        return this.h;
    }

    /* renamed from: h, reason: from getter */
    public final StreamUrl getI() {
        return this.i;
    }

    /* renamed from: i, reason: from getter */
    public final LiveZygoteEventHub getJ() {
        return this.j;
    }

    public final IRoomEventHub j() {
        ILivePlayerClient iLivePlayerClient = this.ah;
        if (iLivePlayerClient != null) {
            return iLivePlayerClient.getEventHub();
        }
        return null;
    }

    /* renamed from: k, reason: from getter */
    public final LiveRoomMetrics getK() {
        return this.k;
    }

    /* renamed from: l, reason: from getter */
    public final Room getM() {
        return this.m;
    }

    public final void a(Room room) {
        String str;
        LiveMode liveMode;
        ImageModel avatarThumb;
        List<String> urls;
        String multiStreamData;
        User owner;
        this.m = room;
        this.al = room != null ? room.getId() : 0L;
        String str2 = "";
        if (room == null || (owner = room.getOwner()) == null || (str = owner.getId()) == null) {
            str = "";
        }
        this.am = str;
        this.R = room != null ? room.buildPullUrl() : null;
        this.S = room != null ? room.getSdkParams() : null;
        if (room != null && (multiStreamData = room.getMultiStreamData()) != null) {
            str2 = multiStreamData;
        }
        this.T = str2;
        if (room == null || (liveMode = room.getStreamType()) == null) {
            liveMode = LiveMode.VIDEO;
        }
        this.Z = liveMode;
        this.i = room != null ? room.getStreamUrl() : null;
        this.Y = room != null ? room.getStreamSrConfig() : null;
        if (room != null) {
            User owner2 = room.getOwner();
            if (owner2 != null && (avatarThumb = owner2.getAvatarThumb()) != null && (urls = avatarThumb.getUrls()) != null) {
                List<String> list = urls.isEmpty() ? null : urls;
                if (list != null) {
                    this.u = list;
                }
            }
            if (room.getMultiStreamData() != null) {
                StreamUrl streamUrl = room.getStreamUrl();
                l.b(streamUrl, "value.streamUrl");
                this.E = streamUrl.getQualityList().size() > 1;
                StreamUrl streamUrl2 = room.getStreamUrl();
                l.b(streamUrl2, "value.streamUrl");
                String multiStreamLowestQualityName = streamUrl2.getMultiStreamLowestQualityName();
                l.b(multiStreamLowestQualityName, "value.streamUrl.multiStreamLowestQualityName");
                this.D = multiStreamLowestQualityName;
                if (this.l) {
                    m();
                    return;
                } else {
                    b(room);
                    return;
                }
            }
            StreamUrl streamUrl3 = room.getStreamUrl();
            l.b(streamUrl3, "value.streamUrl");
            this.E = streamUrl3.getQualities().size() > 1;
            StreamUrl streamUrl4 = room.getStreamUrl();
            l.b(streamUrl4, "value.streamUrl");
            String defaultQuality = streamUrl4.getDefaultQuality();
            l.b(defaultQuality, "value.streamUrl.defaultQuality");
            this.C = defaultQuality;
            StreamUrl streamUrl5 = room.getStreamUrl();
            l.b(streamUrl5, "value.streamUrl");
            String lowestQuality = streamUrl5.getLowestQuality();
            l.b(lowestQuality, "value.streamUrl.lowestQuality");
            this.D = lowestQuality;
        }
    }

    private final void b(Room room) {
        List qualityList;
        StreamUrl streamUrl = room.getStreamUrl();
        if (streamUrl == null || (qualityList = streamUrl.getQualityList()) == null) {
            return;
        }
        int size = ((Collection) ZeusTransformUtils.preCheckCast(qualityList, Collection.class, "com.byted.broadcast.lite")).size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (l.a(((LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(qualityList.get(i), LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite")).sdkKey, this.U)) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            return;
        }
        StreamUrl streamUrl2 = room.getStreamUrl();
        l.b(streamUrl2, "room.streamUrl");
        this.U = streamUrl2.getMultiStreamDefaultQualitySdkKey();
        StreamUrl streamUrl3 = room.getStreamUrl();
        l.b(streamUrl3, "room.streamUrl");
        String multiStreamDefaultQualityName = streamUrl3.getMultiStreamDefaultQualityName();
        l.b(multiStreamDefaultQualityName, "room.streamUrl.multiStreamDefaultQualityName");
        this.C = multiStreamDefaultQualityName;
    }

    public final void m() {
        List qualityList;
        IHostLivePlayerOptions hostLivePlayerOptions = TTLiveSDK.hostService().hostLivePlayerOptions();
        if (hostLivePlayerOptions != null) {
            this.l = false;
            String playerResolution = hostLivePlayerOptions.getPlayerResolution(this.T, this.i);
            if ((((CharSequence) ZeusTransformUtils.preCheckCast(playerResolution, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) && (!l.a(playerResolution, this.U))) {
                this.U = playerResolution;
                StreamUrl streamUrl = this.i;
                if (streamUrl == null || (qualityList = streamUrl.getQualityList()) == null) {
                    return;
                }
                int size = ((Collection) ZeusTransformUtils.preCheckCast(qualityList, Collection.class, "com.byted.broadcast.lite")).size();
                for (int i = 0; i < size; i++) {
                    if (l.a(((LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(qualityList.get(i), LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite")).resolution, playerResolution)) {
                        String str = ((LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(qualityList.get(i), LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite")).name;
                        l.b(str, "qualityList[i].name");
                        this.C = str;
                        return;
                    }
                }
            }
        }
    }

    public final void b(boolean z) {
        this.n = z;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getN() {
        return this.n;
    }

    public final void c(boolean z) {
        this.o = z;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getO() {
        return this.o;
    }

    public final void d(boolean z) {
        this.p = z;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getP() {
        return this.p;
    }

    public final void e(boolean z) {
        this.q = z;
    }

    /* renamed from: q, reason: from getter */
    public final boolean getQ() {
        return this.q;
    }

    public final void f(boolean z) {
        this.r = z;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getR() {
        return this.r;
    }

    public final void g(boolean z) {
        this.s = z;
    }

    /* renamed from: s, reason: from getter */
    public final boolean getS() {
        return this.s;
    }

    public final void h(boolean z) {
        this.t = z;
    }

    /* renamed from: t, reason: from getter */
    public final boolean getT() {
        return this.t;
    }

    public final List<String> u() {
        return this.u;
    }

    public final void i(boolean z) {
        this.v = z;
    }

    /* renamed from: v, reason: from getter */
    public final boolean getV() {
        return this.v;
    }

    public final void a(int i) {
        this.w = i;
    }

    /* renamed from: w, reason: from getter */
    public final int getW() {
        return this.w;
    }

    public final void j(boolean z) {
        this.x = z;
    }

    /* renamed from: x, reason: from getter */
    public final boolean getX() {
        return this.x;
    }

    public final void b(int i) {
        this.y = i;
    }

    /* renamed from: y, reason: from getter */
    public final int getY() {
        return this.y;
    }

    public final void c(int i) {
        this.z = i;
    }

    /* renamed from: z, reason: from getter */
    public final int getZ() {
        return this.z;
    }

    /* renamed from: A, reason: from getter */
    public final boolean getA() {
        return this.A;
    }

    public final void k(boolean z) {
        this.A = z;
    }

    /* renamed from: B, reason: from getter */
    public final boolean getB() {
        return this.B;
    }

    public final void l(boolean z) {
        this.B = z;
    }

    /* renamed from: C, reason: from getter */
    public final String getC() {
        return this.C;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.C = str;
    }

    /* renamed from: D, reason: from getter */
    public final String getD() {
        return this.D;
    }

    /* renamed from: E, reason: from getter */
    public final boolean getE() {
        return this.E;
    }

    /* renamed from: F, reason: from getter */
    public final boolean getF() {
        return this.F;
    }

    public final void m(boolean z) {
        this.F = z;
    }

    /* renamed from: G, reason: from getter */
    public final boolean getG() {
        return this.G;
    }

    public final void n(boolean z) {
        this.G = z;
    }

    /* renamed from: H, reason: from getter */
    public final boolean getH() {
        return this.H;
    }

    public final void o(boolean z) {
        this.H = z;
    }

    /* renamed from: I, reason: from getter */
    public final boolean getI() {
        return this.I;
    }

    public final void p(boolean z) {
        this.I = z;
    }

    /* renamed from: J, reason: from getter */
    public final int getJ() {
        return this.J;
    }

    /* renamed from: K, reason: from getter */
    public final int getK() {
        return this.K;
    }

    /* renamed from: L, reason: from getter */
    public final boolean getL() {
        return this.L;
    }

    /* renamed from: M, reason: from getter */
    public final boolean getM() {
        return this.M;
    }

    /* renamed from: N, reason: from getter */
    public final float getN() {
        return this.N;
    }

    /* renamed from: O, reason: from getter */
    public final float getO() {
        return this.O;
    }

    /* renamed from: P, reason: from getter */
    public final boolean getP() {
        return this.P;
    }

    /* renamed from: Q, reason: from getter */
    public final String getQ() {
        return this.Q;
    }

    /* renamed from: R, reason: from getter */
    public final String getR() {
        return this.R;
    }

    public final void b(String str) {
        this.R = str;
    }

    /* renamed from: S, reason: from getter */
    public final String getS() {
        return this.S;
    }

    public final void c(String str) {
        this.S = str;
    }

    /* renamed from: T, reason: from getter */
    public final String getT() {
        return this.T;
    }

    public final void d(String str) {
        l.d(str, "<set-?>");
        this.T = str;
    }

    /* renamed from: U, reason: from getter */
    public final String getU() {
        return this.U;
    }

    public final void e(String str) {
        this.U = str;
    }

    /* renamed from: V, reason: from getter */
    public final StreamUrlExtra.SrConfig getY() {
        return this.Y;
    }

    /* renamed from: W, reason: from getter */
    public final LiveMode getZ() {
        return this.Z;
    }

    /* renamed from: X, reason: from getter */
    public final com.bytedance.android.livesdk.chatroom.detail.b getAa() {
        return this.aa;
    }

    public final void a(com.bytedance.android.livesdk.chatroom.detail.b bVar) {
        this.aa = bVar;
    }

    /* renamed from: Y, reason: from getter */
    public final g getAb() {
        return this.ab;
    }

    public final void a(g gVar) {
        this.ab = gVar;
    }

    /* renamed from: Z, reason: from getter */
    public final h getAc() {
        return this.ac;
    }

    public final void a(h hVar) {
        this.ac = hVar;
    }

    /* renamed from: aa, reason: from getter */
    public final g getAd() {
        return this.ad;
    }

    public final void b(g gVar) {
        this.ad = gVar;
    }

    public final void a(AutoPageChangeManager autoPageChangeManager) {
        this.ae = autoPageChangeManager;
    }

    /* renamed from: ab, reason: from getter */
    public final AutoPageChangeManager getAe() {
        return this.ae;
    }

    public final void a(Function0<? extends Fragment> function0) {
        Function0<? extends Fragment> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        l.d(function02, "<set-?>");
        this.af = function02;
    }

    public final Function0<Fragment> ac() {
        return this.af;
    }

    public final void a(j jVar) {
        this.ag = jVar;
    }

    /* renamed from: ad, reason: from getter */
    public final j getAg() {
        return this.ag;
    }

    public final RoomContext ae() {
        return (RoomContext) ZeusTransformUtils.preCheckCast(this.ak.invoke(), RoomContext.class, "com.byted.broadcast.lite");
    }

    public final void a(LiveRequest liveRequest) {
        this.ai = liveRequest;
    }

    /* renamed from: af, reason: from getter */
    public final LiveRequest getAi() {
        return this.ai;
    }

    public final boolean a(Bundle bundle) {
        if (this.al <= 0) {
            if ((((CharSequence) ZeusTransformUtils.preCheckCast(this.am, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) && bundle != null) {
                if (bundle.containsKey("live.intent.extra.ROOM_ID")) {
                    this.al = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
                }
                if (bundle.containsKey("live.intent.extra.USER_ID")) {
                    String string = bundle.getString("live.intent.extra.USER_ID", "");
                    l.b(string, "args.getString(ILiveRoom…agment.EXTRA_USER_ID, \"\")");
                    this.am = string;
                }
                if (bundle.containsKey("enter_from_user_id")) {
                    this.f.b(bundle.getString("enter_from_user_id", ""));
                }
                if (bundle.containsKey("live.SCREEN_ORIENTATION")) {
                    this.w = bundle.getInt("live.SCREEN_ORIENTATION");
                }
                this.ap = bundle;
                return true;
            }
        }
        return false;
    }

    public final void ag() {
        this.ah = LiveRoomPlayer.curRoomPlayer(this.al, this.t).createPlayer();
    }

    public final ILivePlayerClient ah() {
        return LiveRoomPlayer.curRoomPlayer(this.al, this.t).player();
    }

    /* compiled from: RoomSession.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/RoomSession$Builder;", "", "()V", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "extra", "Landroid/os/Bundle;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "roomContextProvider", "Lkotlin/Function0;", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "roomId", "", "userId", "", "build", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "bundle", "provider", "id", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private Context a;
        private Function0<RoomContext> b;
        private long c;
        private String d;
        private com.bytedance.ies.sdk.widgets.a e;
        private LifecycleOwner f;
        private Bundle g;

        public a() {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "ServiceManager.getServic…xt::class.java).context()");
            this.a = ZeusTransformUtils.wrapperContext(context, "com.byted.broadcast.lite");
            this.b = (Function0) ZeusTransformUtils.preCheckCast(C0066a.a, Function0.class, "com.byted.broadcast.lite");
            this.d = "";
            this.g = new Bundle();
        }

        /* compiled from: RoomSession.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.room.e$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class C0066a extends m implements Function0<RoomContext> {
            public static final C0066a a = new C0066a();

            C0066a() {
                super(0);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RoomContext invoke() {
                return new RoomContext();
            }
        }

        public final a a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a a(Function0<RoomContext> function0) {
            Function0<RoomContext> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            l.d(function02, "provider");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).b = function02;
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a a(long j) {
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).c = j;
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a a(String str) {
            l.d(str, "id");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).d = str;
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a a(com.bytedance.ies.sdk.widgets.a aVar) {
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).e = aVar;
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a a(LifecycleOwner lifecycleOwner) {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
            l.d(lifecycleOwner2, "lifecycleOwner");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).f = lifecycleOwner2;
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a a(Bundle bundle) {
            l.d(bundle, "bundle");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).g = bundle;
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final RoomSession a() {
            return new RoomSession(this.a, this.b, this.c, this.d, this.e, this.f, this.g, null);
        }
    }
}
