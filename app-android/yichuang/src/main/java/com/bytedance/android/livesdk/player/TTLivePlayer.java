package com.bytedance.android.livesdk.player;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.android.live.player.utils.PlayerALogger;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.api.ITTLivePlayerEventNotifier;
import com.bytedance.android.livesdk.player.model.ExtraSurfaceParams;
import com.bytedance.android.livesdk.player.model.LiveStreamData;
import com.bytedance.android.livesdk.player.model.LiveStreamSdkParams;
import com.bytedance.android.livesdk.player.model.LiveStreamVrInfo;
import com.bytedance.android.livesdk.player.utils.PlayerPerformanceUtils;
import com.bytedance.android.livesdk.player.utils.TTLivePlayerHelper;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.LiveStreamType;
import com.bytedance.android.livesdkapi.model.PlayerLivePlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerNetAdapterConfig;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.BuildConfig;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.geckox.Constants;
import com.ss.texturerender.VideoSurface;
import com.ss.videoarch.a.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: TTLivePlayer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b)\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0012\u0010S\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010VH\u0003J\u0010\u0010W\u001a\u00020T2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0010\u0010X\u001a\u00020T2\u0006\u0010Y\u001a\u00020ZH\u0003J\b\u0010[\u001a\u00020TH\u0003J\u0010\u0010\\u001a\u00020T2\u0006\u0010]\u001a\u00020$H\u0003J\b\u0010^\u001a\u00020TH\u0003J\b\u0010_\u001a\u00020TH\u0003J\b\u0010`\u001a\u00020TH\u0003J\b\u0010a\u001a\u00020TH\u0003J\b\u0010b\u001a\u00020TH\u0003J\u0010\u0010c\u001a\u00020T2\u0006\u0010d\u001a\u00020\u000bH\u0003J\u0010\u0010e\u001a\u00020T2\u0006\u0010f\u001a\u000200H\u0003J\u0010\u0010g\u001a\u00020T2\u0006\u0010h\u001a\u000200H\u0003J\u001a\u0010i\u001a\u00020T2\u0006\u0010j\u001a\u00020$2\b\u0010k\u001a\u0004\u0018\u00010$H\u0003J0\u0010i\u001a\u00020T2\b\u0010l\u001a\u0004\u0018\u00010$2\u0014\u0010m\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$\u0018\u00010n2\u0006\u0010o\u001a\u00020pH\u0003J\u0010\u0010q\u001a\u00020T2\u0006\u0010r\u001a\u000200H\u0003J\u0012\u0010s\u001a\u00020T2\b\u0010t\u001a\u0004\u0018\u00010uH\u0003J\u0010\u0010v\u001a\u00020T2\u0006\u0010w\u001a\u00020$H\u0002J\u0010\u0010x\u001a\u00020T2\u0006\u0010y\u001a\u000200H\u0003J\u0010\u0010z\u001a\u00020T2\u0006\u0010{\u001a\u000200H\u0002J\u0010\u0010|\u001a\u00020T2\u0006\u0010}\u001a\u000200H\u0003J\u0012\u0010~\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010VH\u0003J\u0012\u0010\u007f\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010VH\u0003J\u0012\u0010\u0080\u0001\u001a\u00020T2\u0007\u0010\u0081\u0001\u001a\u00020\u000bH\u0002J\u0013\u0010\u0082\u0001\u001a\u00020T2\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0002J\u0012\u0010\u0085\u0001\u001a\u00020T2\u0007\u0010\u0086\u0001\u001a\u000200H\u0003J\u0011\u0010\u0087\u0001\u001a\u00020T2\u0006\u0010N\u001a\u000207H\u0003J\u0012\u0010\u0088\u0001\u001a\u00020T2\u0007\u0010\u0089\u0001\u001a\u000200H\u0002J\u0013\u0010\u008a\u0001\u001a\u00020T2\b\u0010\u008b\u0001\u001a\u00030\u008c\u0001H\u0003J\u0012\u0010\u008d\u0001\u001a\u00020T2\u0007\u0010\u008e\u0001\u001a\u00020$H\u0002J\u0012\u0010\u008f\u0001\u001a\u00020T2\u0007\u0010\u0090\u0001\u001a\u000200H\u0003J\u0013\u0010\u0091\u0001\u001a\u00020T2\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u0001J\u0015\u0010\u0094\u0001\u001a\u00020T2\n\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0096\u0001H\u0003J\u0011\u0010\u0097\u0001\u001a\u00020T2\u0006\u0010N\u001a\u000207H\u0003J\t\u0010\u0098\u0001\u001a\u00020TH\u0003J\t\u0010\u0099\u0001\u001a\u00020TH\u0003J\u0012\u0010\u009a\u0001\u001a\u00020T2\u0007\u0010\u009b\u0001\u001a\u00020$H\u0003J6\u0010\u009c\u0001\u001a\u00020T2\u0007\u0010\u009d\u0001\u001a\u0002072\u0007\u0010\u009e\u0001\u001a\u0002072\u0007\u0010\u009f\u0001\u001a\u0002072\u0007\u0010 \u0001\u001a\u0002072\u0007\u0010¡\u0001\u001a\u00020\u000bH\u0016J\f\u0010¢\u0001\u001a\u0005\u0018\u00010£\u0001H\u0016J\f\u0010¤\u0001\u001a\u0005\u0018\u00010\u0096\u0001H\u0016J\u000b\u0010¥\u0001\u001a\u0004\u0018\u00010DH\u0016J\u000b\u0010¦\u0001\u001a\u0004\u0018\u00010$H\u0016J\u0017\u0010§\u0001\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$\u0018\u00010nH\u0016J\u001f\u0010¨\u0001\u001a\u00030©\u00012\u0007\u0010ª\u0001\u001a\u00020\u000b2\n\u0010«\u0001\u001a\u0005\u0018\u00010¬\u0001H\u0002J\u000b\u0010\u00ad\u0001\u001a\u0004\u0018\u00010$H\u0016J\t\u0010®\u0001\u001a\u00020\u000bH\u0016J\u0013\u0010¯\u0001\u001a\u0002002\b\u0010°\u0001\u001a\u00030©\u0001H\u0016J\u0011\u0010±\u0001\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0003\u0010²\u0001J\t\u0010³\u0001\u001a\u000200H\u0016J\u0011\u0010´\u0001\u001a\u00020T2\u0006\u0010Y\u001a\u00020ZH\u0016J\t\u0010µ\u0001\u001a\u00020TH\u0016J\u0011\u0010¶\u0001\u001a\u00020T2\u0006\u0010]\u001a\u00020$H\u0016J\t\u0010·\u0001\u001a\u00020TH\u0016J\u001b\u0010¸\u0001\u001a\u00020T2\u0007\u0010¹\u0001\u001a\u00020$2\u0007\u0010º\u0001\u001a\u00020$H\u0002J\t\u0010»\u0001\u001a\u00020TH\u0016J\t\u0010¼\u0001\u001a\u00020TH\u0016J\t\u0010½\u0001\u001a\u00020TH\u0016J\u001d\u0010¾\u0001\u001a\u00020T2\b\u0010¿\u0001\u001a\u00030À\u00012\b\u0010Á\u0001\u001a\u00030Â\u0001H\u0016J4\u0010Ã\u0001\u001a\u00020T2)\u0010Á\u0001\u001a$\u0012\u0019\u0012\u0017\u0018\u00010£\u0001¢\u0006\u000f\bÅ\u0001\u0012\n\bÆ\u0001\u0012\u0005\b\b(Ç\u0001\u0012\u0004\u0012\u00020T0Ä\u0001H\u0016J\u0011\u0010È\u0001\u001a\u00020T2\u0006\u0010d\u001a\u00020\u000bH\u0016J\u0013\u0010É\u0001\u001a\u00020T2\b\u0010Ê\u0001\u001a\u00030©\u0001H\u0002J\u001d\u0010É\u0001\u001a\u00020T2\b\u0010Ê\u0001\u001a\u00030©\u00012\b\u0010Ë\u0001\u001a\u00030\u008c\u0001H\u0002J\u0011\u0010Ì\u0001\u001a\u00020T2\u0006\u0010f\u001a\u000200H\u0016J\u0011\u0010Í\u0001\u001a\u00020T2\u0006\u0010h\u001a\u000200H\u0016J\u0012\u0010Î\u0001\u001a\u00020T2\u0007\u0010Ï\u0001\u001a\u000207H\u0016J\u0019\u0010Ð\u0001\u001a\u00020T2\u0006\u0010j\u001a\u00020$2\u0006\u0010k\u001a\u00020$H\u0016J-\u0010Ð\u0001\u001a\u00020T2\u0006\u0010l\u001a\u00020$2\u0012\u0010m\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0n2\u0006\u0010o\u001a\u00020pH\u0016J\u0011\u0010Ñ\u0001\u001a\u00020T2\u0006\u0010r\u001a\u000200H\u0016J\u0013\u0010Ò\u0001\u001a\u00020T2\b\u0010t\u001a\u0004\u0018\u00010uH\u0016J\u0012\u0010Ó\u0001\u001a\u00020T2\u0007\u0010Ô\u0001\u001a\u000200H\u0016J\u0012\u0010Õ\u0001\u001a\u00020T2\u0007\u0010Ô\u0001\u001a\u000200H\u0016J\u0012\u0010Ö\u0001\u001a\u00020T2\u0007\u0010Ô\u0001\u001a\u000200H\u0016J\u0015\u0010×\u0001\u001a\u00020T2\n\u0010Ø\u0001\u001a\u0005\u0018\u00010\u0096\u0001H\u0016J\u0014\u0010Ù\u0001\u001a\u00020T2\t\u0010Ú\u0001\u001a\u0004\u0018\u00010uH\u0016J\u0012\u0010Û\u0001\u001a\u00020T2\u0007\u0010\u0081\u0001\u001a\u00020\u000bH\u0016J\u001f\u0010Ü\u0001\u001a\u00020T2\t\u0010Ý\u0001\u001a\u0004\u0018\u00010$2\t\u0010Þ\u0001\u001a\u0004\u0018\u00010$H\u0016J\u0012\u0010ß\u0001\u001a\u00020T2\u0007\u0010\u0086\u0001\u001a\u000200H\u0016J\u0012\u0010à\u0001\u001a\u00020T2\u0007\u0010\u0089\u0001\u001a\u000200H\u0016J\u0013\u0010á\u0001\u001a\u00020T2\b\u0010\u008b\u0001\u001a\u00030\u008c\u0001H\u0016J\u0012\u0010â\u0001\u001a\u00020T2\u0007\u0010\u008e\u0001\u001a\u00020$H\u0016J\u0012\u0010ã\u0001\u001a\u00020T2\u0007\u0010\u0090\u0001\u001a\u000200H\u0016J$\u0010ä\u0001\u001a\u00020T2\u0007\u0010Ô\u0001\u001a\u0002002\u0007\u0010å\u0001\u001a\u0002002\u0007\u0010æ\u0001\u001a\u00020\u000bH\u0016J\u0015\u0010ç\u0001\u001a\u00020T2\n\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0096\u0001H\u0016J\t\u0010è\u0001\u001a\u00020TH\u0002J\u0012\u0010é\u0001\u001a\u00020T2\u0007\u0010ê\u0001\u001a\u00020\u000bH\u0016J\t\u0010ë\u0001\u001a\u00020TH\u0016J\t\u0010ì\u0001\u001a\u00020TH\u0016J\u0012\u0010í\u0001\u001a\u00020T2\u0007\u0010\u009b\u0001\u001a\u00020$H\u0016R\u0014\u0010\n\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0014\u0010\u001a\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\rR\u0014\u0010\u001c\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0014\u0010 \u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\rR\u000e\u0010\"\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001b\u0010)\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b+\u0010,R\u0014\u0010/\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00101R\u0014\u00102\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00101R\u0014\u00103\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00101R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R$\u0010?\u001a\u0002072\u0006\u0010>\u001a\u0002078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b@\u00109\"\u0004\bA\u0010BR\u0014\u0010C\u001a\u00020D8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010G\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010&R\u000e\u0010I\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010J\u001a\u00020K8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR$\u0010N\u001a\u0002072\u0006\u0010>\u001a\u0002078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bO\u00109\"\u0004\bP\u0010BR\u0010\u0010Q\u001a\u0004\u0018\u00010RX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006î\u0001"}, d2 = {"Lcom/bytedance/android/livesdk/player/TTLivePlayer;", "Lcom/bytedance/android/livesdk/player/api/ITTLivePlayer;", "Landroid/os/Handler$Callback;", "builder", "Lcom/bytedance/android/livesdk/player/LivePlayerBuilder;", "eventNotify", "Lcom/bytedance/android/livesdk/player/api/ITTLivePlayerEventNotifier;", "playerContext", "Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "(Lcom/bytedance/android/livesdk/player/LivePlayerBuilder;Lcom/bytedance/android/livesdk/player/api/ITTLivePlayerEventNotifier;Lcom/bytedance/android/livesdk/player/LivePlayerContext;)V", "PANORAMA_SENSOR_POS_START_FIX", "", "getPANORAMA_SENSOR_POS_START_FIX", "()I", "PANORAMA_SENSOR_POS_START_ORI", "getPANORAMA_SENSOR_POS_START_ORI", "VR_CONTENT_TYPE_PANO_2D", "getVR_CONTENT_TYPE_PANO_2D", "VR_CONTENT_TYPE_SIDE_BY_SIDE_3D", "getVR_CONTENT_TYPE_SIDE_BY_SIDE_3D", "VR_CONTENT_TYPE_TOP_AND_BOTTOM_3D", "getVR_CONTENT_TYPE_TOP_AND_BOTTOM_3D", "VR_FOV_180", "getVR_FOV_180", "VR_FOV_360", "getVR_FOV_360", "VR_SCOPIC_TYPE_MONO", "getVR_SCOPIC_TYPE_MONO", "VR_SCOPIC_TYPE_STEREO", "getVR_SCOPIC_TYPE_STEREO", "VR_SCOPIC_TYPE_UNKNOWN", "getVR_SCOPIC_TYPE_UNKNOWN", "blurInitResult", "getBlurInitResult", "curVrDirectMode", "currentResolution", "", "getCurrentResolution", "()Ljava/lang/String;", "getEventNotify", "()Lcom/bytedance/android/livesdk/player/api/ITTLivePlayerEventNotifier;", "imageScaleMap", "Landroid/util/SparseIntArray;", "getImageScaleMap", "()Landroid/util/SparseIntArray;", "imageScaleMap$delegate", "Lkotlin/Lazy;", "isBufferFull", "", "()Z", "isOSPlayer", "isPlaying", "livePlayer", "Lcom/ss/videoarch/liveplayer/VideoLiveManager;", "maxVolume", "", "getMaxVolume", "()F", "playThread", "Landroid/os/HandlerThread;", "getPlayerContext", "()Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "value", "playerVolume", "getPlayerVolume", "setPlayerVolume", "(F)V", "staticLog", "Lorg/json/JSONObject;", "getStaticLog", "()Lorg/json/JSONObject;", "streamFormat", "getStreamFormat", "useInnerHandlerThread", "videoSize", "Landroid/graphics/Point;", "getVideoSize", "()Landroid/graphics/Point;", "volume", "getVolume", "setVolume", "workHandler", "Landroid/os/Handler;", "_cropSurfaceOrSurfaceHolder", "", Api.COL_PARAM, "Lcom/bytedance/android/livesdk/player/model/ExtraSurfaceParams;", "_init", "_onTouchEvent", Api.KEY_V1, "Landroid/view/MotionEvent;", "_pause", "_preload", "streamInfoJson", "_prepareAsync", "_release", "_releaseAsync", "_releaseThread", "_reset", "_seekBy", "shift", "_setBackgroundStatus", "isBackground", "_setBlur", "blur", "_setDataSource", "pullStreamData", "defaultResolution", "url", "headers", "", "streamType", "Lcom/bytedance/android/livesdkapi/model/LiveStreamType;", "_setDisableVideoRender", "disableVideoRender", "_setDisplay", "surfaceHolder", "Landroid/view/SurfaceHolder;", "_setDrmInfo", "drmInfo", "_setEnableDynamicSr", "enableDynamicSr", "_setEnableSharpen", "enableSharpen", "_setEnableSr", "enableSr", "_setExtraSurface", "_setExtraSurfaceHolder", "_setImageLayout", "layout", "_setLiveParams", "liveParams", "Lcom/bytedance/android/livesdk/player/model/LiveParams;", "_setMute", "mute", "_setPlayerVolume", "_setPreviewFlag", "isPreview", "_setProcessAudioAddr", "audioAddr", "", "_setProjectKey", Api.KEY_ENCRYPT_RESP_KEY, "_setSeiOpen", "openSEI", "_setSuperResolutionOptions", "srOption", "Lcom/bytedance/android/livesdk/player/model/SuperResolutionOption;", "_setSurfaceDisplay", "surface", "Landroid/view/Surface;", "_setVolume", "_start", "_stop", "_switchResolution", "resolutionKey", "cropSurfaceOrSurfaceHolder", "x", "y", "width", "height", "type", "getBitmap", "Landroid/graphics/Bitmap;", "getCurrentSurface", "getFirstFrameBlockInfo", "getLivePlayerState", "getLiveStreamBaseInfo", "getMessage", "Landroid/os/Message;", "what", "obj", "", "getPlayerState", "getVoiceDB", "handleMessage", "msg", "isPreloading", "()Ljava/lang/Boolean;", "isSrUsed", "onTouchEvent", "pause", "preload", "prepareAsync", "printDebugLog", "tag", PlayerMonitorEvent.LEVEL_INFO, "release", "releaseAsync", "reset", "saveBytebuffer", "bundle", "Landroid/os/Bundle;", "callback", "Lcom/ss/texturerender/VideoSurface$SaveFrameCallback;", "saveFrame", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "bitmap", "seekBy", "sendMessage", "message", "delayMills", "setBackgroundStatus", "setBlur", "setBlurStrength", "blurStrength", "setDataSource", "setDisableVideoRender", "setDisplay", "setEnableDynamicSr", "enabled", "setEnableSharpen", "setEnableSr", "setExtraSurface", "extraSurface", "setExtraSurfaceHolder", "extraSurfaceHolder", "setImageLayout", "setLiveParams", "enterMethod", "enterAction", "setMute", "setPreviewFlag", "setProcessAudioAddr", "setProjectKey", "setSeiOpen", "setSuperResolutionOptions", "antiAlias", "strength", "setSurfaceDisplay", "setVRParams", "setVrDirectMode", "mode", "start", "stop", "switchResolution", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.al, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class TTLivePlayer implements Handler.Callback, ITTLivePlayer {
    private com.ss.videoarch.a.i a;
    private Handler b;
    private HandlerThread c;
    private boolean d;
    private final kotlin.g e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;
    private int m;
    private final ITTLivePlayerEventNotifier n;
    private final LivePlayerContext o;

    private final void d(String str, String str2) {
    }

    private final SparseIntArray y() {
        return (SparseIntArray) ZeusTransformUtils.preCheckCast(this.e.a(), SparseIntArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(com.bytedance.android.livesdk.player.model.h hVar) {
    }

    public TTLivePlayer(LivePlayerBuilder livePlayerBuilder, ITTLivePlayerEventNotifier iTTLivePlayerEventNotifier, LivePlayerContext livePlayerContext) {
        ITTLivePlayerEventNotifier iTTLivePlayerEventNotifier2 = (ITTLivePlayerEventNotifier) ZeusTransformUtils.wrapperContextForParams(iTTLivePlayerEventNotifier, ITTLivePlayerEventNotifier.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(livePlayerBuilder, "builder");
        kotlin.jvm.internal.l.e(iTTLivePlayerEventNotifier2, "eventNotify");
        kotlin.jvm.internal.l.e(livePlayerContext, "playerContext");
        this.n = iTTLivePlayerEventNotifier2;
        this.o = livePlayerContext;
        this.e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.f = -1;
        this.g = 1;
        this.h = 1;
        this.i = 2;
        this.j = 1;
        this.k = 1;
        this.l = 2;
        this.m = ILivePlayerVRController.INSTANCE.getPANORAMA_DIRECT_MODE_BOTH_SENSOR_TOUCH();
        HandlerThread handlerThread = new HandlerThread("single-live-player-thread", 10);
        this.c = handlerThread;
        if (handlerThread != null) {
            handlerThread.start();
        }
        this.d = true;
        HandlerThread handlerThread2 = this.c;
        this.b = new Handler(handlerThread2 != null ? handlerThread2.getLooper() : null, (Handler.Callback) ZeusTransformUtils.preCheckCast(this, Handler.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        d("TTLivePlayer", "init: ");
        a(a(18, livePlayerBuilder));
    }

    /* compiled from: TTLivePlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/util/SparseIntArray;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.al$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<SparseIntArray> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SparseIntArray invoke() {
            SparseIntArray sparseIntArray = new SparseIntArray(4);
            sparseIntArray.put(0, 0);
            sparseIntArray.put(1, 1);
            sparseIntArray.put(2, 2);
            sparseIntArray.put(3, 3);
            return sparseIntArray;
        }
    }

    private final Message a(int i, Object obj) {
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.obj = obj;
        kotlin.jvm.internal.l.c(obtain, "message");
        return obtain;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a(String str, Map<String, String> map, LiveStreamType liveStreamType) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(str, "url");
        kotlin.jvm.internal.l.e(map2, "headers");
        kotlin.jvm.internal.l.e(liveStreamType, "streamType");
        d("TTLivePlayer", "setDataSource: with url");
        a(a(2, new com.bytedance.android.livesdk.player.model.b(str, map2, liveStreamType)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a(String str, String str2) {
        kotlin.jvm.internal.l.e(str, "pullStreamData");
        kotlin.jvm.internal.l.e(str2, "defaultResolution");
        d("TTLivePlayer", "setDataSource: with pull stream data");
        a(a(1, new com.bytedance.android.livesdk.player.model.a(str, str2)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a() {
        d("TTLivePlayer", "prepareAsync: ");
        a(a(4, (Object) null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a(String str) {
        kotlin.jvm.internal.l.e(str, "streamInfoJson");
        d("TTLivePlayer", "preload: ");
        a(a(32, str));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void b() {
        d("TTLivePlayer", "start: ");
        a(a(3, (Object) null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void c() {
        d("TTLivePlayer", "pause: ");
        a(a(11, (Object) null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void d() {
        d("TTLivePlayer", "stop: ");
        a(a(12, (Object) null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void e() {
        d("TTLivePlayer", "release: ");
        a(a(13, (Object) null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void f() {
        d("TTLivePlayer", "releaseAsync: ");
        a(a(14, (Object) null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public Boolean g() {
        if (this.a != null) {
            return Boolean.valueOf(TTLivePlayerHelper.a.a(this.a));
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a(long j) {
        d("TTLivePlayer", "setAudioAddr: ");
        a(a(34, Long.valueOf(j)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public Bitmap h() {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            return iVar.y();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a(int i) {
        d("TTLivePlayer", "seekTo: " + i);
        a(a(24, Integer.valueOf(i)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a(boolean z) {
        d("TTLivePlayer", "setMute: " + z);
        a(a(7, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void b(boolean z) {
        d("TTLivePlayer", "setDisableVideoRender: " + z);
        a(a(23, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a(Surface surface) {
        d("TTLivePlayer", "setSurfaceDisplay: " + surface);
        a(a(5, surface));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a(SurfaceHolder surfaceHolder) {
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        d("TTLivePlayer", "setDisplay: ");
        a(a(6, surfaceHolder2));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a(float f) {
        Bundle bundle = new Bundle();
        bundle.putInt("action", 20);
        bundle.putInt("effect_type", 10);
        bundle.putFloat("float_value", f);
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(bundle);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void c(boolean z) {
        d("TTLivePlayer", "setBlur:" + z + ' ');
        a(a(28, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void b(int i) {
        LivePlayerAdapter.a.a(this.a, 6, i);
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a(MotionEvent motionEvent) {
        kotlin.jvm.internal.l.e(motionEvent, Api.KEY_V1);
        d("TTLivePlayer", "onTouchEvent: ");
        a(a(33, MotionEvent.obtain(motionEvent)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public float i() {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            return iVar.x();
        }
        return 0.0f;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void b(float f) {
        d("TTLivePlayer", "setPlayerVolume: ");
        a(a(22, Float.valueOf(f)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void b(String str) {
        kotlin.jvm.internal.l.e(str, "resolutionKey");
        a(a(10, str));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a(float f, float f2, float f3, float f4, int i) {
        a(a(31, new ExtraSurfaceParams(f, (1 - f2) - f4, f3, f4, null, null, i, 48, null)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void b(Surface surface) {
        d("TTLivePlayer", "setExtraSurface: ");
        a(a(29, new ExtraSurfaceParams(-1.0f, -1.0f, -1.0f, -1.0f, surface, null, 0, 96, null)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void b(SurfaceHolder surfaceHolder) {
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        d("TTLivePlayer", "setExtraSurfaceHolder: ");
        a(a(30, new ExtraSurfaceParams(-1.0f, -1.0f, -1.0f, -1.0f, null, surfaceHolder2, 0, 80, null)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void d(boolean z) {
        d("TTLivePlayer", "setSeiOpen: ");
        a(a(9, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a(boolean z, boolean z2, int i) {
        a(a(16, new com.bytedance.android.livesdk.player.model.h(z, z2, i)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void e(boolean z) {
        a(a(162, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void f(boolean z) {
        a(a(161, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public boolean j() {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            return iVar.X();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void g(boolean z) {
        a(a(27, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void c(int i) {
        a(a(17, Integer.valueOf(i)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public JSONObject k() {
        JSONObject A;
        com.ss.videoarch.a.i iVar = this.a;
        return (iVar == null || (A = iVar.A()) == null) ? new JSONObject() : A;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public Surface l() {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            return iVar.B();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public String m() {
        i.c r;
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar == null || (r = iVar.r()) == null) {
            return null;
        }
        return r.name();
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public String n() {
        i.o s;
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar == null || (s = iVar.s()) == null) {
            return null;
        }
        return s.name();
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public JSONObject o() {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            return iVar.t();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void h(boolean z) {
        a(a(19, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void b(String str, String str2) {
        a(a(21, new com.bytedance.android.livesdk.player.model.d(str, str2)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public Map<String, String> p() {
        long j;
        Object obj;
        Map<String, String> b2;
        com.ss.videoarch.a.i iVar = this.a;
        JSONObject t = iVar != null ? iVar.t() : null;
        Object opt = t != null ? t.opt("start_play_time") : null;
        if (!ZeusTransformUtils.instanceOf(opt, Long.class)) {
            opt = null;
        }
        Long l = (Long) ZeusTransformUtils.preCheckCast(opt, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long longValue = l != null ? l.longValue() : 0L;
        Object opt2 = t != null ? t.opt("sdk_dns_analysis_end") : null;
        if (!ZeusTransformUtils.instanceOf(opt2, Long.class)) {
            opt2 = null;
        }
        Long l2 = (Long) ZeusTransformUtils.preCheckCast(opt2, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long longValue2 = l2 != null ? l2.longValue() : 0L;
        Object opt3 = t != null ? t.opt("player_dns_analysis_end") : null;
        if (!ZeusTransformUtils.instanceOf(opt3, Long.class)) {
            opt3 = null;
        }
        Long l3 = (Long) ZeusTransformUtils.preCheckCast(opt3, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long longValue3 = l3 != null ? l3.longValue() : 0L;
        Object opt4 = t != null ? t.opt("tcp_connect_end") : null;
        if (!ZeusTransformUtils.instanceOf(opt4, Long.class)) {
            opt4 = null;
        }
        Long l4 = (Long) ZeusTransformUtils.preCheckCast(opt4, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long longValue4 = l4 != null ? l4.longValue() : 0L;
        Object opt5 = t != null ? t.opt("tcp_first_package_end") : null;
        if (!ZeusTransformUtils.instanceOf(opt5, Long.class)) {
            opt5 = null;
        }
        Long l5 = (Long) ZeusTransformUtils.preCheckCast(opt5, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long longValue5 = l5 != null ? l5.longValue() : 0L;
        Object opt6 = t != null ? t.opt("first_video_package_end") : null;
        if (!ZeusTransformUtils.instanceOf(opt6, Long.class)) {
            opt6 = null;
        }
        Long l6 = (Long) ZeusTransformUtils.preCheckCast(opt6, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long longValue6 = l6 != null ? l6.longValue() : 0L;
        if (t != null) {
            obj = t.opt("first_video_frame_decode_end");
            j = longValue6;
        } else {
            j = longValue6;
            obj = null;
        }
        if (!ZeusTransformUtils.instanceOf(obj, Long.class)) {
            obj = null;
        }
        Long l7 = (Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long longValue7 = l7 != null ? l7.longValue() : 0L;
        Object opt7 = t != null ? t.opt("first_frame_render_end") : null;
        if (!ZeusTransformUtils.instanceOf(opt7, Long.class)) {
            opt7 = null;
        }
        Long l8 = (Long) ZeusTransformUtils.preCheckCast(opt7, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long longValue8 = l8 != null ? l8.longValue() : 0L;
        com.ss.videoarch.a.i iVar2 = this.a;
        if (iVar2 == null || (b2 = iVar2.b()) == null) {
            return null;
        }
        b2.put("sdk_dns_analysis_cost", String.valueOf(PlayerPerformanceUtils.a.a(longValue, longValue2)));
        b2.put("player_dns_analysis_cost", String.valueOf(PlayerPerformanceUtils.a.a(longValue2, longValue3)));
        b2.put("tcp_connect_cost", String.valueOf(PlayerPerformanceUtils.a.a(longValue3, longValue4)));
        b2.put("tcp_first_package_cost", String.valueOf(PlayerPerformanceUtils.a.a(longValue4, longValue5)));
        long j2 = j;
        b2.put("first_video_package_cost", String.valueOf(PlayerPerformanceUtils.a.a(longValue5, j2)));
        b2.put("first_video_frame_decode_cost", String.valueOf(PlayerPerformanceUtils.a.a(j2, longValue7)));
        b2.put("first_frame_render_cost", String.valueOf(PlayerPerformanceUtils.a.a(longValue7, longValue8)));
        return b2;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void i(boolean z) {
        a(a(25, Boolean.valueOf(z)));
    }

    /* compiled from: TTLivePlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.al$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b implements Runnable {
        final /* synthetic */ TTLivePlayer a;
        final /* synthetic */ Function1 b;

        b(TTLivePlayer tTLivePlayer, Function1 function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = tTLivePlayer;
            this.b = function12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function1 function1 = this.b;
            com.ss.videoarch.a.i iVar = this.a.a;
            function1.invoke(iVar != null ? iVar.y() : null);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a(Function1<? super Bitmap, kotlin.ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(function12, "callback");
        Handler handler = this.b;
        if (handler != null) {
            handler.post((Runnable) ZeusTransformUtils.preCheckCast(new b(this, function12), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void a(Bundle bundle, VideoSurface.SaveFrameCallback saveFrameCallback) {
        VideoSurface.SaveFrameCallback saveFrameCallback2 = (VideoSurface.SaveFrameCallback) ZeusTransformUtils.wrapperContextForParams(saveFrameCallback, VideoSurface.SaveFrameCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(bundle, "bundle");
        kotlin.jvm.internal.l.e(saveFrameCallback2, "callback");
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(bundle, saveFrameCallback2);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public int q() {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            return iVar.w();
        }
        return 0;
    }

    private final void a(Message message) {
        message.arg1 = hashCode();
        a(message, 0L);
    }

    private final void a(Message message, long j) {
        HandlerThread handlerThread = this.c;
        if (handlerThread != null) {
            if (!(handlerThread.isAlive() && !handlerThread.isInterrupted())) {
                handlerThread = null;
            }
            if (handlerThread != null) {
                if (this.b == null) {
                    this.b = new Handler(handlerThread.getLooper(), (Handler.Callback) ZeusTransformUtils.preCheckCast(this, Handler.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                Handler handler = this.b;
                if (handler != null) {
                    handler.sendMessageDelayed(message, j);
                }
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        kotlin.jvm.internal.l.e(msg, "msg");
        if (msg.arg1 != hashCode()) {
            return false;
        }
        int i = msg.what;
        if (i == 161) {
            Object obj = msg.obj;
            Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            o(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
            return true;
        }
        if (i != 162) {
            switch (i) {
                case 1:
                    Object obj2 = msg.obj;
                    Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.model.DataSourceNew");
                    com.bytedance.android.livesdk.player.model.a aVar = (com.bytedance.android.livesdk.player.model.a) ZeusTransformUtils.preCheckCast(obj2, com.bytedance.android.livesdk.player.model.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String str = aVar.a;
                    kotlin.jvm.internal.l.c(str, "dsn.pullStreamData");
                    c(str, aVar.b);
                    return true;
                case 2:
                    Object obj3 = msg.obj;
                    Objects.requireNonNull(obj3, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.model.DataSourceOld");
                    com.bytedance.android.livesdk.player.model.b bVar = (com.bytedance.android.livesdk.player.model.b) ZeusTransformUtils.preCheckCast(obj3, com.bytedance.android.livesdk.player.model.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String str2 = bVar.a;
                    Map<String, String> map = bVar.b;
                    LiveStreamType liveStreamType = bVar.c;
                    kotlin.jvm.internal.l.c(liveStreamType, "dso.streamType");
                    b(str2, map, liveStreamType);
                    return true;
                case 3:
                    B();
                    return true;
                case 4:
                    A();
                    return true;
                case 5:
                    Object obj4 = msg.obj;
                    c((Surface) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj4, Surface.class) ? obj4 : null, Surface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return true;
                case 6:
                    Object obj5 = msg.obj;
                    c((SurfaceHolder) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj5, SurfaceHolder.class) ? obj5 : null, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return true;
                case 7:
                    Object obj6 = msg.obj;
                    Objects.requireNonNull(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                    j(((Boolean) ZeusTransformUtils.preCheckCast(obj6, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
                    return true;
                case 8:
                    Object obj7 = msg.obj;
                    Objects.requireNonNull(obj7, "null cannot be cast to non-null type kotlin.Float");
                    c(((Float) ZeusTransformUtils.preCheckCast(obj7, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue());
                    return true;
                case 9:
                    Object obj8 = msg.obj;
                    Objects.requireNonNull(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                    m(((Boolean) ZeusTransformUtils.preCheckCast(obj8, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
                    return true;
                case 10:
                    Object obj9 = msg.obj;
                    Objects.requireNonNull(obj9, "null cannot be cast to non-null type kotlin.String");
                    d((String) ZeusTransformUtils.preCheckCast(obj9, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return true;
                case 11:
                    D();
                    return true;
                case 12:
                    E();
                    return true;
                case 13:
                    F();
                    return true;
                case 14:
                    G();
                    return true;
                case 15:
                    z();
                    return true;
                case 16:
                    Object obj10 = msg.obj;
                    Objects.requireNonNull(obj10, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.model.SuperResolutionOption");
                    a((com.bytedance.android.livesdk.player.model.h) ZeusTransformUtils.preCheckCast(obj10, com.bytedance.android.livesdk.player.model.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return true;
                case 17:
                    Object obj11 = msg.obj;
                    Objects.requireNonNull(obj11, "null cannot be cast to non-null type kotlin.Int");
                    e(((Integer) ZeusTransformUtils.preCheckCast(obj11, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                    return true;
                case 18:
                    if (!ZeusTransformUtils.instanceOf(msg.obj, LivePlayerBuilder.class)) {
                        return true;
                    }
                    Object obj12 = msg.obj;
                    Objects.requireNonNull(obj12, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.LivePlayerBuilder");
                    a((LivePlayerBuilder) ZeusTransformUtils.preCheckCast(obj12, LivePlayerBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return true;
                case 19:
                    Object obj13 = msg.obj;
                    Objects.requireNonNull(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                    q(((Boolean) ZeusTransformUtils.preCheckCast(obj13, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
                    return true;
                case 20:
                    Object obj14 = msg.obj;
                    Objects.requireNonNull(obj14, "null cannot be cast to non-null type kotlin.String");
                    e((String) ZeusTransformUtils.preCheckCast(obj14, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return true;
                case 21:
                    Object obj15 = msg.obj;
                    Objects.requireNonNull(obj15, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.model.LiveParams");
                    a((com.bytedance.android.livesdk.player.model.d) ZeusTransformUtils.preCheckCast(obj15, com.bytedance.android.livesdk.player.model.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return true;
                case 22:
                    Object obj16 = msg.obj;
                    Objects.requireNonNull(obj16, "null cannot be cast to non-null type kotlin.Float");
                    d(((Float) ZeusTransformUtils.preCheckCast(obj16, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue());
                    return true;
                case NewToolbarButtonConstants.TOOLBAR_VR /* 23 */:
                    Object obj17 = msg.obj;
                    Objects.requireNonNull(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                    l(((Boolean) ZeusTransformUtils.preCheckCast(obj17, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
                    return true;
                case NewToolbarButtonConstants.TOOLBAR_MORE /* 24 */:
                    Object obj18 = msg.obj;
                    Objects.requireNonNull(obj18, "null cannot be cast to non-null type kotlin.Int");
                    d(((Integer) ZeusTransformUtils.preCheckCast(obj18, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                    return true;
                case 25:
                    Object obj19 = msg.obj;
                    Objects.requireNonNull(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                    r(((Boolean) ZeusTransformUtils.preCheckCast(obj19, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
                    return true;
                default:
                    switch (i) {
                        case 27:
                            Object obj20 = msg.obj;
                            Objects.requireNonNull(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            p(((Boolean) ZeusTransformUtils.preCheckCast(obj20, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
                            return true;
                        case 28:
                            Object obj21 = msg.obj;
                            Objects.requireNonNull(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            k(((Boolean) ZeusTransformUtils.preCheckCast(obj21, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
                            return true;
                        case BuildConfig.SDK_TARGET_VERSION /* 29 */:
                            Object obj22 = msg.obj;
                            b((ExtraSurfaceParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj22, ExtraSurfaceParams.class) ? obj22 : null, ExtraSurfaceParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                            return true;
                        case 30:
                            Object obj23 = msg.obj;
                            c((ExtraSurfaceParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj23, ExtraSurfaceParams.class) ? obj23 : null, ExtraSurfaceParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                            return true;
                        case Constants.EventMessageType.SubType.ACTIVE_UNZIP /* 31 */:
                            Object obj24 = msg.obj;
                            a((ExtraSurfaceParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj24, ExtraSurfaceParams.class) ? obj24 : null, ExtraSurfaceParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                            return true;
                        case 32:
                            Object obj25 = msg.obj;
                            Objects.requireNonNull(obj25, "null cannot be cast to non-null type kotlin.String");
                            c((String) ZeusTransformUtils.preCheckCast(obj25, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                            return true;
                        case 33:
                            Object obj26 = msg.obj;
                            Objects.requireNonNull(obj26, "null cannot be cast to non-null type android.view.MotionEvent");
                            b((MotionEvent) ZeusTransformUtils.preCheckCast(obj26, MotionEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                            return true;
                        case 34:
                            Object obj27 = msg.obj;
                            Objects.requireNonNull(obj27, "null cannot be cast to non-null type kotlin.Long");
                            b(((Long) ZeusTransformUtils.preCheckCast(obj27, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
                            return true;
                        default:
                            return true;
                    }
            }
        }
        Object obj28 = msg.obj;
        Objects.requireNonNull(obj28, "null cannot be cast to non-null type kotlin.Boolean");
        n(((Boolean) ZeusTransformUtils.preCheckCast(obj28, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
        return true;
    }

    private final void a(LivePlayerBuilder livePlayerBuilder) {
        try {
            this.a = livePlayerBuilder.b();
        } catch (IllegalArgumentException e) {
            PlayerALogger.e(e.toString());
        } catch (NullPointerException e2) {
            e2.printStackTrace();
        }
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(44, 0);
        }
    }

    private final void z() {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.j();
        }
    }

    private final void b(String str, Map<String, String> map, LiveStreamType liveStreamType) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str != null) {
            if (kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "://", 0, false, 6, (Object) null) <= 0) {
                Uri parse = Uri.parse("file://" + str);
                kotlin.jvm.internal.l.c(parse, "Uri.parse(\"file://$url\")");
                com.ss.videoarch.a.i iVar = this.a;
                if (iVar != null) {
                    iVar.c(parse.toString());
                    return;
                }
                return;
            }
            Uri parse2 = Uri.parse(str);
            kotlin.jvm.internal.l.c(parse2, "Uri.parse(url)");
            com.ss.videoarch.a.c_.d[] dVarArr = {new com.ss.videoarch.a.c_.d(parse2.toString(), (String) null, map2 != null ? (String) ZeusTransformUtils.preCheckCast(map2.get(ITTLivePlayer.Headers.INSTANCE.a()), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "")};
            com.ss.videoarch.a.i iVar2 = this.a;
            if (iVar2 != null) {
                iVar2.a(dVarArr);
            }
        }
    }

    private final void c(String str, String str2) {
        com.ss.videoarch.a.i iVar;
        com.ss.videoarch.a.i iVar2 = this.a;
        if (iVar2 != null) {
            iVar2.b(str);
        }
        if (StringUtils.isEmpty(str2) || (iVar = this.a) == null) {
            return;
        }
        iVar.a(43, str2);
    }

    private final void b(MotionEvent motionEvent) {
        PlayerALogger.d("TTLivePlayer", "TTLivePlayer@{" + hashCode() + "} , vr event:" + motionEvent);
        LivePlayerAdapter.a.a(this.a, motionEvent);
    }

    private final void A() {
        com.ss.videoarch.a.i iVar;
        Context context;
        com.ss.videoarch.a.i iVar2;
        com.ss.videoarch.a.i iVar3;
        com.ss.videoarch.a.i iVar4;
        com.ss.videoarch.a.i iVar5 = this.a;
        if (iVar5 != null) {
            iVar5.a(2, 0);
        }
        PlayerNetAdapterConfig playerNetAdapterConfig = (PlayerNetAdapterConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerNetAdapterConfig.class), PlayerNetAdapterConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (playerNetAdapterConfig.getEnable()) {
            com.ss.videoarch.a.i iVar6 = this.a;
            if (iVar6 != null) {
                iVar6.a(18, 0);
            }
            com.ss.videoarch.a.i iVar7 = this.a;
            if (iVar7 != null) {
                iVar7.a(19, playerNetAdapterConfig.getHurrySpeed());
            }
            com.ss.videoarch.a.i iVar8 = this.a;
            if (iVar8 != null) {
                iVar8.a(17, playerNetAdapterConfig.getHurryTime());
            }
            com.ss.videoarch.a.i iVar9 = this.a;
            if (iVar9 != null) {
                iVar9.a(20, playerNetAdapterConfig.getSlowSpeed());
            }
            com.ss.videoarch.a.i iVar10 = this.a;
            if (iVar10 != null) {
                iVar10.a(21, playerNetAdapterConfig.getSlowTime());
            }
        }
        PlayerLivePlayerConfig playerLivePlayerConfig = (PlayerLivePlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerLivePlayerConfig.class), PlayerLivePlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (playerLivePlayerConfig.getH264DecodeEnable()) {
            com.ss.videoarch.a.i iVar11 = this.a;
            if (iVar11 != null) {
                iVar11.a(35, 1);
            }
            com.ss.videoarch.a.i iVar12 = this.a;
            if (iVar12 != null) {
                iVar12.a(33, 1);
            }
            com.ss.videoarch.a.i iVar13 = this.a;
            if (iVar13 != null) {
                iVar13.a(34, 0);
            }
        }
        if (playerLivePlayerConfig.getByteVc1DecodeEnable() && (iVar4 = this.a) != null) {
            iVar4.a(36, 1);
        }
        if (!playerLivePlayerConfig.getFastOpenEnable() && (iVar3 = this.a) != null) {
            iVar3.a(40, 0);
        }
        if (playerLivePlayerConfig.getNtpEnable() && (iVar2 = this.a) != null) {
            iVar2.a(42, 1);
        }
        try {
            ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
            File externalCacheDir = (hostService == null || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? null : context.getExternalCacheDir();
            if (externalCacheDir != null && (iVar = this.a) != null) {
                iVar.a(72, externalCacheDir.getAbsolutePath());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        com.ss.videoarch.a.i iVar14 = this.a;
        if (iVar14 != null) {
            iVar14.a(9, 2);
        }
        C();
        com.ss.videoarch.a.i iVar15 = this.a;
        if (iVar15 != null) {
            iVar15.h();
        }
    }

    private final void c(String str) {
        if (this.a != null) {
            TTLivePlayerHelper.a.a(this.a, str);
        }
    }

    private final void B() {
        com.ss.videoarch.a.i iVar;
        Context context;
        com.ss.videoarch.a.i iVar2;
        PlayerNetAdapterConfig playerNetAdapterConfig = (PlayerNetAdapterConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerNetAdapterConfig.class), PlayerNetAdapterConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (playerNetAdapterConfig.getEnable()) {
            com.ss.videoarch.a.i iVar3 = this.a;
            if (iVar3 != null) {
                iVar3.a(18, 0);
            }
            com.ss.videoarch.a.i iVar4 = this.a;
            if (iVar4 != null) {
                iVar4.a(19, playerNetAdapterConfig.getHurrySpeed());
            }
            com.ss.videoarch.a.i iVar5 = this.a;
            if (iVar5 != null) {
                iVar5.a(17, playerNetAdapterConfig.getHurryTime());
            }
            com.ss.videoarch.a.i iVar6 = this.a;
            if (iVar6 != null) {
                iVar6.a(20, playerNetAdapterConfig.getSlowSpeed());
            }
            com.ss.videoarch.a.i iVar7 = this.a;
            if (iVar7 != null) {
                iVar7.a(21, playerNetAdapterConfig.getSlowTime());
            }
        }
        PlayerLivePlayerConfig playerLivePlayerConfig = (PlayerLivePlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerLivePlayerConfig.class), PlayerLivePlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (playerLivePlayerConfig.getH264DecodeEnable()) {
            com.ss.videoarch.a.i iVar8 = this.a;
            if (iVar8 != null) {
                iVar8.a(35, 1);
            }
            com.ss.videoarch.a.i iVar9 = this.a;
            if (iVar9 != null) {
                iVar9.a(33, 1);
            }
            com.ss.videoarch.a.i iVar10 = this.a;
            if (iVar10 != null) {
                iVar10.a(34, 0);
            }
        }
        if (playerLivePlayerConfig.getByteVc1DecodeEnable() && (iVar2 = this.a) != null) {
            iVar2.a(36, 1);
        }
        try {
            ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
            File externalCacheDir = (hostService == null || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? null : context.getExternalCacheDir();
            if (externalCacheDir != null && (iVar = this.a) != null) {
                iVar.a(72, externalCacheDir.getAbsolutePath());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        com.ss.videoarch.a.i iVar11 = this.a;
        if (iVar11 != null) {
            iVar11.a(9, 2);
        }
        C();
        com.ss.videoarch.a.i iVar12 = this.a;
        if (iVar12 != null) {
            iVar12.h();
        }
    }

    private final void C() {
        LiveStreamSdkParams c;
        LiveStreamData t = this.o.getT();
        LiveStreamVrInfo a2 = (t == null || (c = t.getC()) == null) ? null : c.getA();
        LiveStreamData t2 = this.o.getT();
        if ((t2 != null && !t2.b()) || a2 == null) {
            LivePlayerAdapter.a.a(this.a, 2, 0);
            return;
        }
        LivePlayerAdapter.a.a(this.a, 2, 1);
        LivePlayerAdapter.a.a(this.a, 3, 1);
        LivePlayerAdapter.a.a(this.a, 4, this.h);
        if (this.o.getU()) {
            LivePlayerAdapter.a.a(this.a, 5, a2.getC());
            LivePlayerAdapter.a.a(this.a, 6, this.m);
            LivePlayerAdapter.a.a(this.a, 7, a2.getB());
            LivePlayerAdapter.a.a(this.a, 8, a2.getA());
        }
    }

    private final void D() {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.g();
        }
    }

    private final void E() {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.i();
        }
    }

    private final void a(ExtraSurfaceParams extraSurfaceParams) {
        Bundle bundle = new Bundle();
        if (extraSurfaceParams != null) {
            bundle.putFloat("x", extraSurfaceParams.getX());
        }
        if (extraSurfaceParams != null) {
            bundle.putFloat("y", extraSurfaceParams.getY());
        }
        if (extraSurfaceParams != null) {
            bundle.putFloat("width", extraSurfaceParams.getWidth());
        }
        if (extraSurfaceParams != null) {
            bundle.putFloat("height", extraSurfaceParams.getHight());
        }
        bundle.putInt("use_effect", 1);
        bundle.putInt("effect_type", 11);
        Integer valueOf = extraSurfaceParams != null ? Integer.valueOf(extraSurfaceParams.getCropType()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            bundle.putInt("action", 21);
        } else if (valueOf != null && valueOf.intValue() == 1) {
            bundle.putInt("action", 35);
        }
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(bundle);
        }
    }

    private final void b(ExtraSurfaceParams extraSurfaceParams) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.b(extraSurfaceParams != null ? extraSurfaceParams.getSurface() : null);
        }
    }

    private final void c(ExtraSurfaceParams extraSurfaceParams) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.b(extraSurfaceParams != null ? extraSurfaceParams.getSurfaceHolder() : null);
        }
    }

    private final void F() {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.n();
        }
        H();
    }

    private final void G() {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.o();
        }
        H();
    }

    private final void H() {
        if (this.d) {
            HandlerThread handlerThread = this.c;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            HandlerThread handlerThread2 = this.c;
            if (handlerThread2 != null) {
                handlerThread2.interrupt();
            }
        }
    }

    private final void j(boolean z) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(Boolean.valueOf(z));
        }
    }

    private final void k(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putInt("action", 19);
        bundle.putInt("effect_type", 10);
        bundle.putInt("int_value", z ? 1 : 0);
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(bundle);
        }
    }

    private final void l(boolean z) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.b(Boolean.valueOf(z));
        }
    }

    private final void c(Surface surface) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(surface);
        }
    }

    private final void c(SurfaceHolder surfaceHolder) {
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(surfaceHolder2);
        }
    }

    private final void c(float f) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(f);
        }
    }

    private final void d(float f) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.b(f);
        }
    }

    private final void m(boolean z) {
        com.ss.videoarch.a.i iVar;
        if (z || (iVar = this.a) == null) {
            return;
        }
        iVar.a(41, 0);
    }

    private final void n(boolean z) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(100, z ? 1 : 0);
        }
    }

    private final void o(boolean z) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(76, z ? 1 : 0);
        }
    }

    private final void p(boolean z) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(90, z ? 1 : 0);
        }
    }

    private final void d(String str) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar == null || iVar.a(str)) {
            return;
        }
        this.n.a();
    }

    private final void d(int i) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(77, i);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public boolean r() {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            return iVar.q();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public boolean s() {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            return iVar.p();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public String t() {
        String b2;
        com.ss.videoarch.a.i iVar = this.a;
        return (iVar == null || (b2 = iVar.b(60, "")) == null) ? "" : b2;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public String u() {
        String b2;
        com.ss.videoarch.a.i iVar = this.a;
        return (iVar == null || (b2 = iVar.b(58, "")) == null) ? "" : b2;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public Point v() {
        com.ss.videoarch.a.i iVar = this.a;
        return iVar != null ? new Point(iVar.u(), iVar.v()) : new Point(0, 0);
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public boolean w() {
        com.ss.videoarch.a.i iVar = this.a;
        return iVar != null && iVar.a(78, 0L) == 1;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public int x() {
        return LivePlayerAdapter.a.a(this.a, 1);
    }

    private final void e(int i) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(4, y().get(i));
        }
    }

    private final void q(boolean z) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.b(z);
        }
    }

    private final void e(String str) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.d(str);
        }
    }

    private final void a(com.bytedance.android.livesdk.player.model.d dVar) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(63, dVar.a);
        }
        com.ss.videoarch.a.i iVar2 = this.a;
        if (iVar2 != null) {
            iVar2.a(64, dVar.b);
        }
    }

    private final void r(boolean z) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.a(88, z ? 1 : 0);
        }
    }

    private final void b(long j) {
        com.ss.videoarch.a.i iVar = this.a;
        if (iVar != null) {
            iVar.b(95, j);
        }
        com.ss.videoarch.a.i iVar2 = this.a;
        if (iVar2 != null) {
            iVar2.a(96, 2);
        }
        com.ss.videoarch.a.i iVar3 = this.a;
        if (iVar3 != null) {
            iVar3.a(97, 0);
        }
    }
}
