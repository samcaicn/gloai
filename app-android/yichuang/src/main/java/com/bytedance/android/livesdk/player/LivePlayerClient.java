package com.bytedance.android.livesdk.player;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.live.player.api.ILivePlayerControl;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.api.IPlayerAudioFocusController;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.log.LivePlayerOuterLogger;
import com.bytedance.android.livesdk.player.log.LivePlayerUniformLogger;
import com.bytedance.android.livesdk.player.model.LiveStreamData;
import com.bytedance.android.livesdk.player.monitor.LivePlayerLogger;
import com.bytedance.android.livesdk.player.monitor.LivePlayerLoggerAssembler;
import com.bytedance.android.livesdk.player.utils.PlayerGsonHelper;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.log.ILivePlayerExceptionLogger;
import com.bytedance.android.livesdkapi.log.ILivePlayerUniformLogger;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerExtraViewConfig;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerShareConfig;
import com.bytedance.android.livesdkapi.model.PlayerSurfaceRenderConfig;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.IFrameCallback;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSharedDataManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerBusiness;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerBusinessManager;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerClientContext;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.LivePlayerExtraView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.ss.texturerender.VideoSurface;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: LivePlayerClient.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0084\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010z\u001a\u00020{2\u0006\u0010|\u001a\u00020fH\u0016J\u0010\u0010}\u001a\u00020{2\u0006\u0010~\u001a\u00020SH\u0016J\b\u0010\u007f\u001a\u00020{H\u0016J\t\u0010\u0010\u001a\u00030\u0080\u0001H\u0016J\u0011\u0010\u0081\u0001\u001a\u00020{2\u0006\u0010~\u001a\u00020SH\u0016J\t\u0010\u0082\u0001\u001a\u00020{H\u0016J\u0011\u0010\u0083\u0001\u001a\u00020{2\u0006\u0010~\u001a\u00020SH\u0002J\u001b\u0010\u0084\u0001\u001a\u00020{2\u0007\u0010\u0085\u0001\u001a\u00020G2\u0007\u0010\u0086\u0001\u001a\u00020GH\u0016J\b\u0010\u0014\u001a\u00020CH\u0016J*\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u00012\u0007\u0010\u0003\u001a\u00030\u0089\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u00012\u0007\u0010\u008c\u0001\u001a\u00020\rH\u0016J:\u0010\u008d\u0001\u001a\u00020{2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\b\u0010\u0091\u0001\u001a\u00030\u008f\u00012\b\u0010\u0092\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u0093\u0001\u001a\u00020GH\u0016J\n\u0010\u0094\u0001\u001a\u00030\u008f\u0001H\u0016J\t\u0010\u0095\u0001\u001a\u00020{H\u0016J\u0012\u0010\u0096\u0001\u001a\u00020{2\u0007\u0010\u0096\u0001\u001a\u00020\rH\u0016J\f\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J4\u0010\u0097\u0001\u001a\u00020{2)\u0010\u0099\u0001\u001a$\u0012\u0019\u0012\u0017\u0018\u00010\u0098\u0001¢\u0006\u000f\b\u009b\u0001\u0012\n\b\u009c\u0001\u0012\u0005\b\b(\u009d\u0001\u0012\u0004\u0012\u00020{0\u009a\u0001H\u0016J\n\u0010\u009e\u0001\u001a\u00030\u009f\u0001H\u0016J\f\u0010 \u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0016J\f\u0010¡\u0001\u001a\u0005\u0018\u00010¢\u0001H\u0016J\u000b\u0010£\u0001\u001a\u0004\u0018\u00010\u001bH\u0016J\u0018\u0010¤\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0018\u00010¥\u0001H\u0016J\u000b\u0010¦\u0001\u001a\u0004\u0018\u00010\u001bH\u0016J\f\u0010§\u0001\u001a\u0005\u0018\u00010¨\u0001H\u0016J\f\u0010©\u0001\u001a\u0005\u0018\u00010¢\u0001H\u0016J\f\u0010ª\u0001\u001a\u0005\u0018\u00010¨\u0001H\u0016J\f\u0010«\u0001\u001a\u0005\u0018\u00010¬\u0001H\u0016J\t\u0010\u00ad\u0001\u001a\u00020GH\u0016J\b\u0010+\u001a\u00020\u001bH\u0016J\u0012\u0010®\u0001\u001a\u00020\r2\u0007\u0010¯\u0001\u001a\u00020\rH\u0002J\t\u0010°\u0001\u001a\u00020\rH\u0016J\u0011\u0010±\u0001\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0003\u0010²\u0001J\t\u0010³\u0001\u001a\u00020\rH\u0016J\t\u0010´\u0001\u001a\u00020\rH\u0016J\t\u0010µ\u0001\u001a\u00020\rH\u0016J=\u0010¶\u0001\u001a\u00020{2\u0007\u0010·\u0001\u001a\u00020\u001b2+\b\u0002\u0010¸\u0001\u001a$\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u000207\u0018\u00010¹\u0001j\u0011\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u000207\u0018\u0001`º\u0001J\u000b\u0010»\u0001\u001a\u0004\u0018\u00010?H\u0016J\t\u0010¼\u0001\u001a\u00020{H\u0016J\t\u0010½\u0001\u001a\u00020{H\u0016J2\u0010¾\u0001\u001a\u00020{2'\u0010¿\u0001\u001a\"\u0012\u0015\u0012\u001303¢\u0006\u000e\b\u009b\u0001\u0012\t\b\u009c\u0001\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020{\u0018\u00010\u009a\u0001H\u0016J\u0014\u0010À\u0001\u001a\u00020{2\t\u0010Á\u0001\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010Â\u0001\u001a\u00020{2\u0007\u0010Ã\u0001\u001a\u00020GH\u0016J\t\u0010Ä\u0001\u001a\u00020{H\u0016J\u0015\u0010Å\u0001\u001a\u00020{2\n\u0010Æ\u0001\u001a\u0005\u0018\u00010Ç\u0001H\u0016J\t\u0010È\u0001\u001a\u00020{H\u0016J\t\u0010É\u0001\u001a\u00020{H\u0016J\u0015\u0010Ê\u0001\u001a\u00020{2\n\u0010Ë\u0001\u001a\u0005\u0018\u00010Ì\u0001H\u0016J\u0012\u0010Í\u0001\u001a\u00020{2\u0007\u0010Î\u0001\u001a\u00020\rH\u0016J\t\u0010Ï\u0001\u001a\u00020{H\u0016JO\u0010Ð\u0001\u001a\u00020{2\b\u0010Ñ\u0001\u001a\u00030\u008f\u00012\b\u0010Ò\u0001\u001a\u00030\u008f\u00012\b\u0010Ó\u0001\u001a\u00030\u008f\u00012\b\u0010Ô\u0001\u001a\u00030\u008f\u00012\b\u0010Õ\u0001\u001a\u00030\u008f\u00012\b\u0010Ö\u0001\u001a\u00030\u008f\u00012\b\u0010×\u0001\u001a\u00030\u008f\u0001H\u0016J \u0010Ø\u0001\u001a\u00020{2\n\u0010Ù\u0001\u001a\u0005\u0018\u00010¢\u00012\t\u0010Ú\u0001\u001a\u0004\u0018\u00010\u001bH\u0016J\t\u0010Û\u0001\u001a\u00020{H\u0016J\u001d\u0010Ü\u0001\u001a\u00020{2\u0007\u0010Ý\u0001\u001a\u00020G2\t\u0010Þ\u0001\u001a\u0004\u0018\u00010\u001bH\u0016J\u0014\u0010ß\u0001\u001a\u00020{2\t\u0010à\u0001\u001a\u0004\u0018\u00010\u001bH\u0016J\u0014\u0010á\u0001\u001a\u00020{2\t\u0010â\u0001\u001a\u0004\u0018\u00010\u001bH\u0016J\t\u0010ã\u0001\u001a\u00020{H\u0016J\t\u0010ä\u0001\u001a\u00020{H\u0016J\u0015\u0010å\u0001\u001a\u00020{2\n\u0010æ\u0001\u001a\u0005\u0018\u00010¨\u0001H\u0016J\u0013\u0010ç\u0001\u001a\u00020{2\b\u0010Ù\u0001\u001a\u00030è\u0001H\u0016J\u0012\u0010é\u0001\u001a\u00020{2\u0007\u0010Ã\u0001\u001a\u00020GH\u0016J\u001b\u0010ê\u0001\u001a\u00020{2\u0007\u0010\u0091\u0001\u001a\u00020G2\u0007\u0010\u0092\u0001\u001a\u00020GH\u0016J\t\u0010ë\u0001\u001a\u00020{H\u0016J\u0012\u0010ì\u0001\u001a\u00020\r2\u0007\u0010í\u0001\u001a\u00020\u0015H\u0016J\u0012\u0010î\u0001\u001a\u00020{2\u0007\u0010ï\u0001\u001a\u00020\u001bH\u0016J\t\u0010ð\u0001\u001a\u00020\rH\u0016J\u0012\u0010ñ\u0001\u001a\u00020{2\u0007\u0010ò\u0001\u001a\u00020fH\u0016J\u001c\u0010ó\u0001\u001a\u00020\u001b2\b\u0010ô\u0001\u001a\u00030õ\u00012\u0007\u0010ö\u0001\u001a\u00020\rH\u0002J\t\u0010÷\u0001\u001a\u00020{H\u0016J<\u0010ø\u0001\u001a\u00020{2\b\u0010ô\u0001\u001a\u00030õ\u00012'\u0010¿\u0001\u001a\"\u0012\u0015\u0012\u001303¢\u0006\u000e\b\u009b\u0001\u0012\t\b\u009c\u0001\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020{\u0018\u00010\u009a\u0001H\u0002J\t\u0010ù\u0001\u001a\u00020{H\u0016J\u001d\u0010ú\u0001\u001a\u00020{2\b\u0010û\u0001\u001a\u00030ü\u00012\b\u0010\u0099\u0001\u001a\u00030ý\u0001H\u0016J4\u0010þ\u0001\u001a\u00020{2)\u0010\u0099\u0001\u001a$\u0012\u0019\u0012\u0017\u0018\u00010\u0098\u0001¢\u0006\u000f\b\u009b\u0001\u0012\n\b\u009c\u0001\u0012\u0005\b\b(\u009d\u0001\u0012\u0004\u0012\u00020{0\u009a\u0001H\u0016J\u0012\u0010ÿ\u0001\u001a\u00020{2\u0007\u0010\u0080\u0002\u001a\u00020GH\u0016J\u0015\u0010\u0081\u0002\u001a\u00020{2\n\u0010\u0082\u0002\u001a\u0005\u0018\u00010¢\u0001H\u0002J\u0012\u0010\u0083\u0002\u001a\u00020{2\u0007\u0010\u0084\u0002\u001a\u00020\rH\u0016J\u0014\u0010\u0085\u0002\u001a\u00020{2\t\u0010\u0086\u0002\u001a\u0004\u0018\u00010AH\u0016J\u0014\u0010\u0087\u0002\u001a\u00020{2\t\b\u0001\u0010\u0088\u0002\u001a\u00020GH\u0016J\u0013\u0010\u0089\u0002\u001a\u00020{2\b\u0010\u008a\u0002\u001a\u00030\u008f\u0001H\u0016J\u0012\u0010\u008b\u0002\u001a\u00020{2\u0007\u0010\u008c\u0002\u001a\u00020\tH\u0016J\u0013\u0010\u008d\u0002\u001a\u00020{2\b\u0010\u008e\u0002\u001a\u00030\u008f\u0002H\u0016J\u0012\u0010\u0090\u0002\u001a\u00020{2\u0007\u0010\u0091\u0002\u001a\u00020GH\u0016J\t\u0010V\u001a\u00030\u0092\u0002H\u0016J\t\u0010\u0093\u0002\u001a\u00020{H\u0016J\u0013\u0010\u0093\u0002\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0013\u0010\u0094\u0002\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J<\u0010\u0095\u0002\u001a\u00020{2\b\u0010ô\u0001\u001a\u00030õ\u00012'\u0010¿\u0001\u001a\"\u0012\u0015\u0012\u001303¢\u0006\u000e\b\u009b\u0001\u0012\t\b\u009c\u0001\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020{\u0018\u00010\u009a\u0001H\u0016J<\u0010\u0096\u0002\u001a\u00020{2\b\u0010ô\u0001\u001a\u00030õ\u00012'\u0010¿\u0001\u001a\"\u0012\u0015\u0012\u001303¢\u0006\u000e\b\u009b\u0001\u0012\t\b\u009c\u0001\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020{\u0018\u00010\u009a\u0001H\u0002J<\u0010\u0097\u0002\u001a\u00020{2\b\u0010ô\u0001\u001a\u00030õ\u00012'\u0010¿\u0001\u001a\"\u0012\u0015\u0012\u001303¢\u0006\u000e\b\u009b\u0001\u0012\t\b\u009c\u0001\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020{\u0018\u00010\u009a\u0001H\u0002J\u0012\u0010\u0098\u0002\u001a\u00020{2\u0007\u0010\u0099\u0002\u001a\u00020\u001bH\u0016J\u0012\u0010\u009a\u0002\u001a\u00020{2\u0007\u0010\u009b\u0002\u001a\u00020\u001bH\u0016J=\u0010\u009a\u0002\u001a\u00020{2\u0007\u0010\u009b\u0002\u001a\u00020\u001b2)\u0010\u009c\u0002\u001a$\u0012\u0017\u0012\u00150õ\u0001¢\u0006\u000f\b\u009b\u0001\u0012\n\b\u009c\u0001\u0012\u0005\b\b(ô\u0001\u0012\u0004\u0012\u00020{\u0018\u00010\u009a\u0001H\u0016J\t\u0010\u009d\u0002\u001a\u00020{H\u0016J\t\u0010\u009e\u0002\u001a\u00020{H\u0016J\u0012\u0010\u009f\u0002\u001a\u00020{2\u0007\u0010 \u0002\u001a\u00020\u001bH\u0016J\u0013\u0010\u009c\u0002\u001a\u00020{2\b\u0010ô\u0001\u001a\u00030õ\u0001H\u0002J\u0012\u0010¡\u0002\u001a\u00020{2\u0007\u0010\u0091\u0002\u001a\u00020GH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020$X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010'\u001a\u0004\u0018\u00010(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001d\"\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u000fR\u0014\u00100\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u000fR\u000e\u00101\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0016\u00106\u001a\u0004\u0018\u0001078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0016\u0010:\u001a\u0004\u0018\u00010;X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010B\u001a\u00020C¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0014\u0010F\u001a\u00020G8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010L\u001a\u00020M¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0016\u0010P\u001a\u0004\u0018\u00010\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\u001dR\u0016\u0010R\u001a\u0004\u0018\u00010S8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0011\u0010V\u001a\u00020W¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR$\u0010Z\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u000f\"\u0004\b\\u0010\"R\u0010\u0010]\u001a\u0004\u0018\u00010^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010_\u001a\u00020`¢\u0006\b\n\u0000\u001a\u0004\ba\u0010bR*\u0010c\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020f0e0dj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020f0e`gX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010h\u001a\u00020\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u000f\"\u0004\bj\u0010\"R\u0014\u0010k\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010\u001dR>\u0010n\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020G0m2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020G0m8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR&\u0010s\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u000f\"\u0004\bu\u0010\"R\u0013\u0010v\u001a\u0004\u0018\u00010w¢\u0006\b\n\u0000\u001a\u0004\bx\u0010y¨\u0006¢\u0002"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "Lcom/ss/videoarch/liveplayer/ILiveListener;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;", "(Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;)V", "audioFocusController", "Lcom/bytedance/android/livesdk/player/PlayerAudioFocusController;", "audioLostFocusTime", "", "getAudioLostFocusTime", "()J", "bufferFull", "", "getBufferFull", "()Z", "businessManager", "Lcom/bytedance/android/livesdk/player/PlayerBusinessManager;", "getConfig", "()Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context$delegate", "Lkotlin/Lazy;", "currentResolution", "", "getCurrentResolution", "()Ljava/lang/String;", "value", "enableBackgroundStop", "getEnableBackgroundStop", "setEnableBackgroundStop", "(Z)V", "eventHub", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "getEventHub", "()Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "extraRenderView", "Landroid/view/View;", "getExtraRenderView", "()Landroid/view/View;", "identifier", "getIdentifier", "setIdentifier", "(Ljava/lang/String;)V", "isPlaying", "isVideoHorizontal", "lastCdnUrl", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner", "()Landroid/arch/lifecycle/LifecycleOwner;", "liveMode", "", "getLiveMode", "()Ljava/lang/Object;", "livePlayerLogger", "Lcom/bytedance/android/livesdk/player/monitor/LivePlayerLogger;", "getLivePlayerLogger$live_player_impl_saasCnRelease", "()Lcom/bytedance/android/livesdk/player/monitor/LivePlayerLogger;", "livePlayerOuterLogger", "Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerLogger;", "mFrameCallback", "Lcom/bytedance/android/livesdkapi/roomplayer/IFrameCallback;", "outerPlayerContext", "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerClientContext;", "getOuterPlayerContext", "()Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerClientContext;", "playerBlurInitResult", "", "getPlayerBlurInitResult", "()I", "playerBuilder", "Lcom/bytedance/android/livesdk/player/LivePlayerBuilder;", "playerContext", "Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "getPlayerContext", "()Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "pullStreamData", "getPullStreamData", "renderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "getRenderView", "()Lcom/bytedance/android/livesdkapi/view/IRenderView;", "sharedDataManager", "Lcom/bytedance/android/livesdk/player/LivePlayerSharedDataManager;", "getSharedDataManager", "()Lcom/bytedance/android/livesdk/player/LivePlayerSharedDataManager;", "shouldDestroy", "getShouldDestroy", "setShouldDestroy", "spmLogger", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSpmLogger;", "stateMachine", "Lcom/bytedance/android/livesdk/player/LivePlayerStateMachine;", "getStateMachine", "()Lcom/bytedance/android/livesdk/player/LivePlayerStateMachine;", "stopAndReleaseInterceptors", "Ljava/util/ArrayList;", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient$ISharePlayerController;", "Lkotlin/collections/ArrayList;", "stopBarrier", "getStopBarrier", "setStopBarrier", "streamFormat", "getStreamFormat", "Lkotlin/Pair;", "videoSize", "getVideoSize", "()Lkotlin/Pair;", "setVideoSize", "(Lkotlin/Pair;)V", "videoSizeChangeIntercept", "getVideoSizeChangeIntercept", "setVideoSizeChangeIntercept", "vrController", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerVRController;", "getVrController", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerVRController;", "addSharePlayerController", "", "interceptor", "bindRenderView", "view", "blur", "Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerBusinessManager;", "changeRenderView", "clearObservers", "clearSurfaceInfo", "clipRenderViewVertical", "topOffset", "bottomOffset", "createExtraView", "Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView;", "Lcom/bytedance/android/livesdkapi/model/PlayerExtraViewConfig;", "listener", "Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView$Listener;", "useSurfaceView", "cropRenderView", "x", "", "y", "width", "height", "type", "curPlayerVolume", "destroyExtraView", "disableVideoRender", "getBitmap", "Landroid/graphics/Bitmap;", "callback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "bitmap", "getCurrentState", "Lcom/bytedance/android/livesdk/player/State;", "getExtraView", "getFirstFrameBlockInfo", "Lorg/json/JSONObject;", "getLivePlayerState", "getLiveStreamBaseInfo", "", "getPlayerState", "getPlayerSurface", "Landroid/view/Surface;", "getStatsLog", "getViewSurface", "getViewSurfaceTexture", "Landroid/graphics/SurfaceTexture;", "getVoiceDB", "interceptSharePlayerOperation", "isRelease", "isMute", "isPreloading", "()Ljava/lang/Boolean;", "isRtsStream", "isSrUsed", "isVrLive", AppConstants.API_HOST_LOG_PREFIX, "msg", "extras", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "logger", "markStart", "mute", "notifyEventForSharePlayer", "eventListener", "onAbrSwitch", "new_resoultion", "onAudioRenderStall", "stallTime", "onBackground", "onBinarySeiUpdate", "buffer", "Ljava/nio/ByteBuffer;", "onCacheFileCompletion", "onCompletion", LynxVideoManagerLite.EVENT_ON_ERROR, PlayerMonitorEvent.LEVEL_ERROR, "Lcom/ss/videoarch/liveplayer/log/LiveError;", LynxVideoManagerLite.EVENT_ON_FIRST_FRAME, "isFirstFrame", "onForeground", "onHeadPoseUpdate", "quatX", "quatY", "quatZ", "quatW", "posX", "posY", "posZ", "onMonitorLog", Api.KEY_V1, "tag", "onPrepared", "onReportALog", "logLevel", PlayerMonitorEvent.LEVEL_INFO, "onResolutionDegrade", "resolution", "onSeiUpdate", "message", "onStallEnd", "onStallStart", "onTextureRenderDrawFrame", "renderSurface", "onTouchEvent", "Landroid/view/MotionEvent;", "onVideoRenderStall", "onVideoSizeChanged", "pause", "preCreateSurface", "activity", "preload", "streamInfoJson", "release", "removeSharePlayerController", "intercept", "requestStatsLog", "request", "Lcom/bytedance/android/livesdkapi/roomplayer/LiveRequest;", "isSameStream", "resetMark", "resetState", "resume", "saveByteBuffer", "bundle", "Landroid/os/Bundle;", "Lcom/ss/texturerender/VideoSurface$SaveFrameCallback;", "saveFrame", "seekBy", "shift", "sendStreamSwitchLogToSlardar", "object", "setDsr", "enable", "setFrameCallback", "frameCallback", "setImageLayout", "layout", "setPlayerVolume", "volume", "setProcessAudioAddr", "audioAddr", "setUseScene", "scene", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", "setVrDirectMode", "mode", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSharedDataManager;", "stop", "stopAndRelease", IPerformanceManager.MODULE_STREAM, "streamNew", "streamOld", "switchResolution", "resolutionKey", "switchStreamData", "streamData", "updateRequest", "unblur", "unmute", "updateIdentifier", "newIdentifier", "vrWatchMode", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LivePlayerClient implements ILivePlayerClient, com.ss.videoarch.a.b {
    private final PlayerAudioFocusController audioFocusController;
    private final PlayerBusinessManager businessManager;
    private final LivePlayerConfig config;
    private final kotlin.g context$delegate;
    private boolean enableBackgroundStop;
    private final IRoomEventHub eventHub;
    private String identifier;
    private String lastCdnUrl;
    private final LivePlayerLogger livePlayerLogger;
    private final IPlayerLogger livePlayerOuterLogger;
    private volatile IFrameCallback mFrameCallback;
    private final LivePlayerClientContext outerPlayerContext;
    private final LivePlayerBuilder playerBuilder;
    private final LivePlayerContext playerContext;
    private final LivePlayerSharedDataManager sharedDataManager;
    private boolean shouldDestroy;
    private final ILivePlayerSpmLogger spmLogger;
    private final LivePlayerStateMachine stateMachine;
    private ArrayList<WeakReference<ILivePlayerClient.ISharePlayerController>> stopAndReleaseInterceptors;
    private boolean stopBarrier;
    private kotlin.n<Integer, Integer> videoSize;
    private boolean videoSizeChangeIntercept;
    private final ILivePlayerVRController vrController;

    private final Context getContext() {
        return (Context) ZeusTransformUtils.preCheckCast(this.context$delegate.a(), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void onCacheFileCompletion() {
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        a() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            ITTLivePlayer j = LivePlayerClient.this.getPlayerContext().getJ();
            if (j != null) {
                j.c(true);
            }
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class aa extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        aa() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            LivePlayerClient.this.getPlayerContext().getC().l().a((PlayerLoggerMutableLiveData<Boolean>) false, "LivePlayerClient unmute()");
            if (!kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(LivePlayerClient.this.getPlayerContext().getC().l().getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false)) {
                return;
            }
            LiveRequest a = LivePlayerClient.this.getPlayerContext().getA();
            if (a != null) {
                a.setMute(false);
            }
            if (!((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAudioFocusRefactor()) {
                LivePlayerClient.this.getStateMachine().a((Event) ZeusTransformUtils.preCheckCast(Event.UnMute.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else {
                ITTLivePlayer j = LivePlayerClient.this.getPlayerContext().getJ();
                if (j != null) {
                    j.a(false);
                }
            }
            LivePlayerClient.log$default(LivePlayerClient.this, "unmute", null, 2, null);
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<Context> {
        public static final b a = new b();

        b() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Context a() {
            ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
            if (hostService != null) {
                return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return null;
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        f() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            SurfaceTexture f = LivePlayerClient.this.getPlayerContext().getF();
            if (f != null) {
                glide.release();
            }
            Surface g = LivePlayerClient.this.getPlayerContext().getG();
            if (g != null) {
                g.release();
            }
            LivePlayerClient.this.getPlayerContext().a((SurfaceTexture) ZeusTransformUtils.preCheckCast((Object) null, SurfaceTexture.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            LivePlayerClient.this.getPlayerContext().a((Surface) ZeusTransformUtils.preCheckCast((Object) null, Surface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class h extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        h() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            LivePlayerClient.this.getPlayerContext().getC().l().a((PlayerLoggerMutableLiveData<Boolean>) true, "LivePlayerClient mute()");
            if (!kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(LivePlayerClient.this.getPlayerContext().getC().l().getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true)) {
                return;
            }
            LiveRequest a = LivePlayerClient.this.getPlayerContext().getA();
            if (a != null) {
                a.setMute(true);
            }
            if (!((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAudioFocusRefactor()) {
                LivePlayerClient.this.getStateMachine().a((Event) ZeusTransformUtils.preCheckCast(Event.Mute.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else {
                ITTLivePlayer j = LivePlayerClient.this.getPlayerContext().getJ();
                if (j != null) {
                    j.a(true);
                }
            }
            LivePlayerClient.log$default(LivePlayerClient.this, "mute()", null, 2, null);
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class i extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str) {
            super(0);
            this.b = str;
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            LivePlayerClient.log$default(LivePlayerClient.this, "onAbrSwitch new resolution : " + this.b, null, 2, null);
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class j extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(int i) {
            super(0);
            this.b = i;
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            LivePlayerClient.log$default(LivePlayerClient.this, "onAudioRenderStall", null, 2, null);
            LivePlayerClient.this.getPlayerContext().getC().getAudioRenderStall().setValue(Integer.valueOf(this.b));
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class k extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ ByteBuffer b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(ByteBuffer byteBuffer) {
            super(0);
            this.b = byteBuffer;
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            LivePlayerClient.this.getPlayerContext().getC().e().setValue(this.b);
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class l extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        l() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            LivePlayerClient.log$default(LivePlayerClient.this, "onCompletion()", null, 2, null);
            LivePlayerClient.this.getPlayerContext().getC().j().a((PlayerLoggerNextLiveData<Boolean>) true, "LivePlayerClient onCompletion()");
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class m extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ com.ss.videoarch.a.a_.a b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(com.ss.videoarch.a.a_.a aVar, String str, String str2) {
            super(0);
            this.b = aVar;
            this.c = str;
            this.d = str2;
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            LivePlayerUniformLogger g;
            LivePlayerLogger livePlayerLogger = LivePlayerClient.this.getLivePlayerLogger();
            if (livePlayerLogger != null && (g = livePlayerLogger.getG()) != null) {
                ILivePlayerUniformLogger.DefaultImpls.logException$default((ILivePlayerUniformLogger) ZeusTransformUtils.preCheckCast(g, ILivePlayerUniformLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "pull_stream_error", String.valueOf(this.b.a), kotlin.collections.ak.a(kotlin.t.a("error_description", this.c)), false, 8, null);
            }
            PlayerEventHub c = LivePlayerClient.this.getPlayerContext().getC();
            ILivePlayerSpmLogger iLivePlayerSpmLogger = LivePlayerClient.this.spmLogger;
            if (iLivePlayerSpmLogger != null) {
                ILivePlayerSpmLogger.DefaultImpls.logPlayerClient$default(iLivePlayerSpmLogger, "onError() error : " + this.d, null, true, null, 10, null);
            }
            c.j().a((PlayerLoggerNextLiveData<Boolean>) true, "LivePlayerClient onError()");
            if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(c.g().getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false)) {
                c.f().setValue(this.d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class n extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ boolean b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(boolean z) {
            super(0);
            this.b = z;
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            LivePlayerClient.log$default(LivePlayerClient.this, "onFirstFrame(), isFirstFrame: " + this.b, null, 2, null);
            ITTLivePlayer j = LivePlayerClient.this.getPlayerContext().getJ();
            if (j != null) {
                j.c(LivePlayerClient.this.getPlayerContext().getP());
                LiveRequest a = LivePlayerClient.this.getPlayerContext().getA();
                j.a(a != null ? a.getBlurStrength() : 2.0f);
            }
            PlayerEventHub c = LivePlayerClient.this.getPlayerContext().getC();
            if (this.b) {
                c.b().a((PlayerLoggerNextLiveData<Boolean>) true, "LivePlayerClient onFirstFrame()");
            }
            c.k().a((PlayerLoggerNextLiveData<Boolean>) true, "LivePlayerClient onFirstFrame()");
            LivePlayerClient.this.getStateMachine().a((Event) ZeusTransformUtils.preCheckCast(Event.Prepare.FirstFrame.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class o extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(JSONObject jSONObject, String str) {
            super(0);
            this.b = jSONObject;
            this.c = str;
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            ILivePlayerVqosLogger vqosLogger;
            ILivePlayerExceptionLogger exceptionLogger;
            LivePlayerLoggerAssembler h;
            LivePlayerLogger livePlayerLogger = LivePlayerClient.this.getLivePlayerLogger();
            if (livePlayerLogger != null && (h = livePlayerLogger.getH()) != null) {
                h.fillBusinessParamsForStreamTrace(this.b);
            }
            LivePlayerClient.this.getPlayerContext().getC().getPlayMonitorLog().setValue(this.b);
            LivePlayerLogger livePlayerLogger2 = LivePlayerClient.this.getLivePlayerLogger();
            if (livePlayerLogger2 != null && (exceptionLogger = livePlayerLogger2.exceptionLogger()) != null) {
                exceptionLogger.handleDataFromStreamTraceEvent(this.b);
            }
            LivePlayerClient.this.sendStreamSwitchLogToSlardar(this.b);
            LivePlayerLogger livePlayerLogger3 = LivePlayerClient.this.getLivePlayerLogger();
            if (livePlayerLogger3 == null || (vqosLogger = livePlayerLogger3.vqosLogger()) == null) {
                return;
            }
            vqosLogger.asyncSendLiveLogV2(this.b, this.c);
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class p extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        p() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            kotlin.n<Integer, Integer> a;
            Point v;
            LivePlayerClient.log$default(LivePlayerClient.this, "onPrepared()", null, 2, null);
            if (!LivePlayerClient.this.getVideoSizeChangeIntercept()) {
                LivePlayerClient livePlayerClient = LivePlayerClient.this;
                ITTLivePlayer j = livePlayerClient.getPlayerContext().getJ();
                if (j == null || (v = j.v()) == null || (a = kotlin.t.a(Integer.valueOf(v.x), Integer.valueOf(v.y))) == null) {
                    a = kotlin.t.a(0, 0);
                }
                livePlayerClient.setVideoSize(a);
            }
            LivePlayerClient.this.getPlayerContext().getC().a().setValue(true);
            LiveRequest a2 = LivePlayerClient.this.getPlayerContext().getA();
            if ((a2 != null ? a2.getStreamType() : null) == LiveMode.AUDIO) {
                LivePlayerClient.this.getStateMachine().a((Event) ZeusTransformUtils.preCheckCast(Event.Prepare.SurfaceReady.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                LivePlayerClient.this.getStateMachine().a((Event) ZeusTransformUtils.preCheckCast(Event.Prepare.PlayerPrepared.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                if (LivePlayerService.INSTANCE.clientIsPreviewUse((ILivePlayerClient) ZeusTransformUtils.preCheckCast(LivePlayerClient.this, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    LivePlayerClient.this.onFirstFrame(true);
                }
            } else {
                LivePlayerClient.this.getStateMachine().a((Event) ZeusTransformUtils.preCheckCast(Event.Prepare.PlayerPrepared.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            LiveMixedAudioChecker.a((ILivePlayerClient) ZeusTransformUtils.preCheckCast(LivePlayerClient.this, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class q extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(String str) {
            super(0);
            this.b = str;
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            LivePlayerClient.log$default(LivePlayerClient.this, "onResolutionDegrade resolution : " + this.b, null, 2, null);
            LivePlayerClient.this.getPlayerContext().getC().r().setValue(this.b);
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class r extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(String str) {
            super(0);
            this.b = str;
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            LivePlayerClient.this.getPlayerContext().getC().d().setValue(this.b);
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class s extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        s() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            LivePlayerClient.log$default(LivePlayerClient.this, "onStallEnd", null, 2, null);
            LivePlayerClient.this.getPlayerContext().getC().getStallEnd().setValue(true);
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class t extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        t() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            LivePlayerClient.log$default(LivePlayerClient.this, "onStallStart", null, 2, null);
            LivePlayerClient.this.getPlayerContext().getC().getStallStart().setValue(true);
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class u extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ Surface b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(Surface surface) {
            super(0);
            this.b = surface;
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            IFrameCallback iFrameCallback = LivePlayerClient.this.mFrameCallback;
            if (iFrameCallback != null) {
                iFrameCallback.onFrame(this.b);
            }
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class v extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(int i) {
            super(0);
            this.b = i;
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            LivePlayerClient.log$default(LivePlayerClient.this, "onVideoRenderStall", null, 2, null);
            LivePlayerClient.this.getPlayerContext().getC().getVideoRenderStall().setValue(Integer.valueOf(this.b));
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class w extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(int i, int i2) {
            super(0);
            this.b = i;
            this.c = i2;
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            if (LivePlayerClient.this.getVideoSizeChangeIntercept()) {
                return;
            }
            LivePlayerClient.log$default(LivePlayerClient.this, "onVideoSizeChanged()  stream size ->  width : " + this.b + ", height : " + this.c, null, 2, null);
            LivePlayerClient.this.setVideoSize(kotlin.t.a(Integer.valueOf(this.b), Integer.valueOf(this.c)));
            LivePlayerClient.this.getPlayerContext().getC().c().a((PlayerLoggerNextLiveData<kotlin.n<Integer, Integer>>) LivePlayerClient.this.getVideoSize(), "LivePlayerClient onVideoSizeChanged()");
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/graphics/Bitmap;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class x extends kotlin.jvm.internal.m implements Function1<Bitmap, kotlin.ab> {
        final /* synthetic */ LivePlayerClient a;
        final /* synthetic */ Function1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(LivePlayerClient livePlayerClient, Function1 function1) {
            super(1);
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = livePlayerClient;
            this.b = function12;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(Bitmap bitmap) {
            if (bitmap == null) {
                this.a.getBitmap(this.b);
            } else {
                this.b.invoke(bitmap);
            }
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class y extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(long j) {
            super(0);
            this.b = j;
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            ITTLivePlayer j = LivePlayerClient.this.getPlayerContext().getJ();
            if (j != null) {
                j.a(this.b);
            }
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class z extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        z() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            ITTLivePlayer j = LivePlayerClient.this.getPlayerContext().getJ();
            if (j != null) {
                j.c(false);
            }
        }
    }

    public LivePlayerClient(LivePlayerConfig livePlayerConfig) {
        IPlayerLogger iPlayerLogger;
        HashMap business;
        kotlin.jvm.internal.l.e(livePlayerConfig, MetadataParser.ParserState.START_CONFIG);
        this.config = livePlayerConfig;
        this.outerPlayerContext = new LivePlayerClientContext(livePlayerConfig, (ILivePlayerClient) ZeusTransformUtils.preCheckCast(this, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.context$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        LivePlayerLogger livePlayerLogger = ((PlayerMonitorConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerMonitorConfig.class), PlayerMonitorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnable() ? new LivePlayerLogger(this) : null;
        this.livePlayerLogger = livePlayerLogger;
        if (((PlayerMonitorConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerMonitorConfig.class), PlayerMonitorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableOuterLogger()) {
            iPlayerLogger = (IPlayerLogger) ZeusTransformUtils.preCheckCast(new LivePlayerOuterLogger(this, livePlayerLogger != null ? livePlayerLogger.getD() : null), IPlayerLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            iPlayerLogger = null;
        }
        this.livePlayerOuterLogger = iPlayerLogger;
        ILivePlayerSpmLogger d2 = livePlayerLogger != null ? livePlayerLogger.getD() : null;
        this.spmLogger = d2;
        this.eventHub = (IRoomEventHub) ZeusTransformUtils.preCheckCast(new PlayerEventHub(d2), IRoomEventHub.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IRoomEventHub eventHub = getEventHub();
        Objects.requireNonNull(eventHub, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.PlayerEventHub");
        LivePlayerContext livePlayerContext = new LivePlayerContext(context, null, null, null, null, null, (PlayerEventHub) ZeusTransformUtils.preCheckCast(eventHub, PlayerEventHub.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ILivePlayerClient) ZeusTransformUtils.preCheckCast(this, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 62, null);
        this.playerContext = livePlayerContext;
        LivePlayerBuilder a2 = new LivePlayerBuilder((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), livePlayerContext, (ILivePlayerClient) ZeusTransformUtils.preCheckCast(this, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((com.ss.videoarch.a.b) ZeusTransformUtils.preCheckCast(new LiveSdkListenerClientImplProxy(new WeakReference(this)), com.ss.videoarch.a.b_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a2.getJ().a(a2);
        kotlin.ab abVar = kotlin.ab.a;
        this.playerBuilder = a2;
        LivePlayerStateMachine livePlayerStateMachine = new LivePlayerStateMachine(livePlayerContext);
        this.stateMachine = livePlayerStateMachine;
        this.vrController = ((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getVrEnable() ? (ILivePlayerVRController) ZeusTransformUtils.preCheckCast(new LivePlayerVrController(this), ILivePlayerVRController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        this.shouldDestroy = true;
        this.lastCdnUrl = "";
        this.businessManager = new PlayerBusinessManager(this);
        this.audioFocusController = new PlayerAudioFocusController(this);
        this.identifier = livePlayerConfig.getIdentifier();
        this.stopAndReleaseInterceptors = new ArrayList<>();
        this.sharedDataManager = new LivePlayerSharedDataManager();
        LivePlayerStateMachine.a(livePlayerStateMachine, null, 1, null);
        if (d2 != null) {
            ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default(d2, "create player client", null, false, 6, null);
        }
        if (d2 != null) {
            d2.logCallStack("player create");
        }
        if (livePlayerLogger != null) {
            livePlayerLogger.launch();
        }
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        if (hostService != null && (business = hostService.getBusiness()) != null) {
            Iterator it = ((Map) ZeusTransformUtils.preCheckCast(business, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.businessManager.register((Class) ZeusTransformUtils.preCheckCast(entry.getKey(), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (IPlayerBusiness) ZeusTransformUtils.preCheckCast(entry.getValue(), IPlayerBusiness.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getEventObserver(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it2.hasNext()) {
            ((ILivePlayerEventObserver) ZeusTransformUtils.preCheckCast(it2.next(), ILivePlayerEventObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onPlayerCreate((ILivePlayerClient) ZeusTransformUtils.preCheckCast(this, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        this.videoSize = kotlin.t.a(0, 0);
    }

    public final LivePlayerConfig getConfig() {
        return this.config;
    }

    public final LivePlayerClientContext getOuterPlayerContext() {
        return this.outerPlayerContext;
    }

    public boolean getBufferFull() {
        ITTLivePlayer j2 = this.playerContext.getJ();
        return j2 != null && j2.w();
    }

    /* renamed from: getLivePlayerLogger$live_player_impl_saasCnRelease, reason: from getter */
    public final LivePlayerLogger getLivePlayerLogger() {
        return this.livePlayerLogger;
    }

    public boolean getStopBarrier() {
        return this.stopBarrier;
    }

    public void setStopBarrier(boolean z2) {
        this.stopBarrier = z2;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public IRoomEventHub getEventHub() {
        return this.eventHub;
    }

    public final LivePlayerContext getPlayerContext() {
        return this.playerContext;
    }

    public final LivePlayerStateMachine getStateMachine() {
        return this.stateMachine;
    }

    public final ILivePlayerVRController getVrController() {
        return this.vrController;
    }

    public boolean isVideoHorizontal() {
        Point v2;
        ITTLivePlayer j2 = this.playerContext.getJ();
        return (j2 == null || (v2 = j2.v()) == null || v2.x <= v2.y) ? false : true;
    }

    public boolean isPlaying() {
        ITTLivePlayer j2 = this.playerContext.getJ();
        return j2 != null && j2.r();
    }

    public String getStreamFormat() {
        String t2;
        ITTLivePlayer j2 = this.playerContext.getJ();
        return (j2 == null || (t2 = j2.t()) == null) ? "" : t2;
    }

    public Object getLiveMode() {
        LiveRequest a2 = this.playerContext.getA();
        if (a2 != null) {
            return a2.getStreamType();
        }
        return null;
    }

    public String getCurrentResolution() {
        String u2;
        ITTLivePlayer j2 = this.playerContext.getJ();
        return (j2 == null || (u2 = j2.u()) == null) ? "" : u2;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public IRenderView getRenderView() {
        return this.playerContext.getA();
    }

    public View getExtraRenderView() {
        return this.playerContext.getE();
    }

    public String getPullStreamData() {
        LiveRequest a2 = this.playerContext.getA();
        if (a2 != null) {
            return a2.getStreamData();
        }
        return null;
    }

    public boolean getShouldDestroy() {
        return this.shouldDestroy;
    }

    public void setShouldDestroy(boolean z2) {
        this.shouldDestroy = z2;
        this.playerContext.b(z2);
    }

    public boolean getEnableBackgroundStop() {
        return this.enableBackgroundStop;
    }

    public void setEnableBackgroundStop(boolean z2) {
        this.enableBackgroundStop = z2;
        this.playerContext.d(z2);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public LifecycleOwner getLifecycleOwner() {
        return (LifecycleOwner) ZeusTransformUtils.preCheckCast(this.playerContext, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public boolean getVideoSizeChangeIntercept() {
        return this.playerContext.getM();
    }

    public void setVideoSizeChangeIntercept(boolean z2) {
        this.videoSizeChangeIntercept = z2;
        this.playerContext.c(z2);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public int getPlayerBlurInitResult() {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            return j2.x();
        }
        return 0;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final void setIdentifier(String str) {
        kotlin.jvm.internal.l.e(str, "<set-?>");
        this.identifier = str;
    }

    public final LivePlayerSharedDataManager getSharedDataManager() {
        return this.sharedDataManager;
    }

    public void bindRenderView(IRenderView view) {
        IRenderView iRenderView = (IRenderView) ZeusTransformUtils.wrapperContextForParams(view, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(iRenderView, "view");
        if (kotlin.jvm.internal.l.a(iRenderView, this.playerContext.getA())) {
            return;
        }
        this.playerContext.a(iRenderView);
        IRenderView a2 = this.playerContext.getA();
        if (a2 != null) {
            a2.setPlayerLogger(getLivePlayerOuterLogger());
        }
        clearSurfaceInfo(iRenderView);
        if (this.stateMachine.a((Event) ZeusTransformUtils.preCheckCast(Event.Prepare.RenderViewBound.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            getEventHub().getBindRenderView().setValue(iRenderView);
            ILivePlayerSpmLogger iLivePlayerSpmLogger = this.spmLogger;
            if (iLivePlayerSpmLogger != null) {
                ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default(iLivePlayerSpmLogger, "bind render view : " + iRenderView.hashCode(), null, false, 6, null);
            }
        }
        ILivePlayerSpmLogger iLivePlayerSpmLogger2 = this.spmLogger;
        if (iLivePlayerSpmLogger2 != null) {
            iLivePlayerSpmLogger2.logCallStack("bind render view");
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void changeRenderView(IRenderView view) {
        ILivePlayerSpmLogger iLivePlayerSpmLogger;
        IRenderView iRenderView = (IRenderView) ZeusTransformUtils.wrapperContextForParams(view, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(iRenderView, "view");
        this.playerContext.a(iRenderView);
        clearSurfaceInfo(iRenderView);
        if (!this.stateMachine.a((Event) ZeusTransformUtils.preCheckCast(Event.ChangeRenderView.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || (iLivePlayerSpmLogger = this.spmLogger) == null) {
            return;
        }
        ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default(iLivePlayerSpmLogger, "change render view : " + iRenderView.hashCode(), null, false, 6, null);
    }

    private final void clearSurfaceInfo(IRenderView view) {
        IRenderView iRenderView = (IRenderView) ZeusTransformUtils.wrapperContextForParams(view, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (((TextureView) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(iRenderView, TextureView.class) ? null : iRenderView, TextureView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            this.playerContext.a((SurfaceHolder) ZeusTransformUtils.preCheckCast((Object) null, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.playerContext.a((SurfaceHolder.Callback) ZeusTransformUtils.preCheckCast((Object) null, SurfaceHolder.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        if (!ZeusTransformUtils.instanceOf(iRenderView, SurfaceView.class)) {
            iRenderView = null;
        }
        if (((SurfaceView) ZeusTransformUtils.preCheckCast(iRenderView, SurfaceView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            this.playerContext.b((Surface) ZeusTransformUtils.preCheckCast((Object) null, Surface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.playerContext.b((SurfaceTexture) ZeusTransformUtils.preCheckCast((Object) null, SurfaceTexture.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public void switchStreamData(String streamData) {
        kotlin.jvm.internal.l.e(streamData, "streamData");
        switchStreamData(streamData, null);
    }

    public void switchStreamData(String streamData, Function1<? super LiveRequest, kotlin.ab> updateRequest) {
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(updateRequest, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(streamData, "streamData");
        IRenderView renderView = getRenderView();
        ViewParent parent = renderView != null ? renderView.getParent() : null;
        if (!ZeusTransformUtils.instanceOf(parent, LivePlayerView.class)) {
            parent = null;
        }
        LivePlayerView livePlayerView = (LivePlayerView) ZeusTransformUtils.preCheckCast(parent, LivePlayerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerView != null) {
            livePlayerView.disableDelayStopOrRelease();
        }
        stop();
        LiveRequest a2 = this.playerContext.getA();
        if (a2 == null) {
            log$default(this, "switchStreamData,  playerContext.liveRequest == null", null, 2, null);
            return;
        }
        LiveRequest.Builder builder = new LiveRequest.Builder();
        builder.blur(a2.getBlur());
        builder.blurStrength(a2.getBlurStrength());
        builder.enterLiveSource(a2.getEnterLiveSource());
        builder.enterType(a2.getEnterType());
        builder.inBackground(a2.getInBackground());
        builder.mute(a2.getMute());
        builder.openSei(a2.getOpenSei());
        builder.preview(a2.getPreview());
        builder.resolution(a2.getResolution());
        builder.streamData(streamData);
        builder.streamType(a2.getStreamType());
        builder.disableTextureRender(a2.getDisableTextureRender());
        LiveRequest build = builder.build();
        build.setSharePlayer(a2.getSharePlayer());
        build.setLegacyPullUrl(a2.getLegacyPullUrl());
        build.setLegacySdkParams(a2.getLegacySdkParams());
        build.setLegacySrConfig(a2.getLegacySrConfig());
        build.setNeedRePullStream(a2.getNeedRePullStream());
        if (function1 != null) {
        }
        ILivePlayerControl.DefaultImpls.stream$default(this, build, (Function1) null, 2, (Object) null);
    }

    public void stream(LiveRequest request, Function1<? super LifecycleOwner, kotlin.ab> eventListener) {
        Function1<? super LifecycleOwner, kotlin.ab> function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(eventListener, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(request, "request");
        if (((PlayerModularizationConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerModularizationConfig.class), PlayerModularizationConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableV2()) {
            streamNew(request, function1);
        } else {
            streamOld(request, function1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void streamOld(com.bytedance.android.livesdkapi.roomplayer.LiveRequest r18, kotlin.jvm.functions.Function1<? super androidx.lifecycle.LifecycleOwner, kotlin.ab> r19) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerClient.streamOld(com.bytedance.android.livesdkapi.roomplayer.LiveRequest, kotlin.jvm.functions.Function1):void");
    }

    private final void streamNew(LiveRequest request, Function1<? super LifecycleOwner, kotlin.ab> eventListener) {
        Function1<? super LifecycleOwner, kotlin.ab> function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(eventListener, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (((PlayerShareConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerShareConfig.class), PlayerShareConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableDirectStopWhenStream()) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.stopAndReleaseInterceptors, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it.hasNext()) {
                ILivePlayerClient.ISharePlayerController iSharePlayerController = (ILivePlayerClient.ISharePlayerController) ZeusTransformUtils.preCheckCast(((WeakReference) ZeusTransformUtils.preCheckCast(it.next(), WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(), ILivePlayerClient.ISharePlayerController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (iSharePlayerController != null) {
                    iSharePlayerController.directRunStopOrRelease();
                }
            }
        }
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.spmLogger;
        if (iLivePlayerSpmLogger != null) {
            ILivePlayerSpmLogger.DefaultImpls.logPlayerClient$default(iLivePlayerSpmLogger, "streamNew()", null, false, null, 14, null);
        }
        LiveRequest a2 = this.playerContext.getA();
        boolean z2 = a2 != null && a2.isSameStream(request);
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            j2.h(LivePlayerService.INSTANCE.clientIsPreviewUse((ILivePlayerClient) ZeusTransformUtils.preCheckCast(this, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
        clipRenderViewVertical(0, 0);
        if (request.getNeedRePullStream() || !z2) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger2 = this.spmLogger;
            if (iLivePlayerSpmLogger2 != null) {
                ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default(iLivePlayerSpmLogger2, "reset player! needRePullStream : " + request.getNeedRePullStream() + ", isSameStream : " + z2, null, false, 6, null);
            }
            resetState(request, function1);
            return;
        }
        if (function1 != null) {
        }
        if (this.outerPlayerContext.isSharedClient() && kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.playerContext.getC().b().getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true)) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger3 = this.spmLogger;
            if (iLivePlayerSpmLogger3 != null) {
                ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default(iLivePlayerSpmLogger3, "cur is share player! no need re pull stream", null, false, 6, null);
            }
            updateRequest(request);
            this.playerContext.getV().markState(Lifecycle.State.RESUMED);
            if (request.getSharePlayer()) {
                this.playerContext.getC().b().a((PlayerLoggerNextLiveData<Boolean>) true, "LivePlayerClient stream()");
            }
            this.stateMachine.a((Event) ZeusTransformUtils.preCheckCast(new Event.Start(false, 1, null), Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return;
        }
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(getEventHub().getStartPullStream().getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bool == null) {
            bool = false;
        }
        kotlin.jvm.internal.l.c(bool, "eventHub.startPullStream.value ?: false");
        if (bool.booleanValue()) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger4 = this.spmLogger;
            if (iLivePlayerSpmLogger4 != null) {
                ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default(iLivePlayerSpmLogger4, "has launch pull stream!", null, false, 6, null);
                return;
            }
            return;
        }
        resetState(request, function1);
    }

    public void notifyEventForSharePlayer(Function1<? super LifecycleOwner, kotlin.ab> eventListener) {
        IRoomEventHub eventHub = getEventHub();
        eventHub.getVideoSizeChanged().setValue(eventHub.getVideoSizeChanged().getValue());
    }

    private final void resetState(LiveRequest request, Function1<? super LifecycleOwner, kotlin.ab> eventListener) {
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(eventListener, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.spmLogger;
        if (iLivePlayerSpmLogger != null) {
            ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default(iLivePlayerSpmLogger, "reset player to pull stream", null, false, 6, null);
        }
        ILivePlayerSpmLogger iLivePlayerSpmLogger2 = this.spmLogger;
        if (iLivePlayerSpmLogger2 != null) {
            iLivePlayerSpmLogger2.logCallStack("reset player to pull stream");
        }
        updateRequest(request);
        clearObservers();
        if (function1 != null) {
        }
        this.stateMachine.a((Event) ZeusTransformUtils.preCheckCast(Event.Prepare.Reset.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void preload(String streamInfoJson) {
        kotlin.jvm.internal.l.e(streamInfoJson, "streamInfoJson");
        if (this.playerContext.getJ() == null) {
            LivePlayerContext livePlayerContext = this.playerContext;
            LivePlayerBuilder x2 = livePlayerContext.getX();
            livePlayerContext.a(x2 != null ? x2.a() : null);
            ITTLivePlayer j2 = this.playerContext.getJ();
            if (j2 != null) {
                j2.a(streamInfoJson);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public Boolean isPreloading() {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            return j2.g();
        }
        return null;
    }

    public void switchResolution(String resolutionKey) {
        kotlin.jvm.internal.l.e(resolutionKey, "resolutionKey");
        log$default(this, "switchResolution " + resolutionKey, null, 2, null);
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            j2.b(resolutionKey);
        }
    }

    public void stop() {
        stop(null);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public boolean stop(Context context) {
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.spmLogger;
        if (iLivePlayerSpmLogger != null) {
            iLivePlayerSpmLogger.logCallStack("stop");
        }
        if (getStopBarrier()) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger2 = this.spmLogger;
            if (iLivePlayerSpmLogger2 != null) {
                ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default(iLivePlayerSpmLogger2, "stop barrier enable! stop failed!", null, false, 6, null);
            }
            return false;
        }
        if (interceptSharePlayerOperation(false)) {
            return false;
        }
        return this.stateMachine.a((Event) ZeusTransformUtils.preCheckCast(Event.Stop.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public boolean stopAndRelease(Context context) {
        if (!((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFixSearchExtraView()) {
            destroyExtraView();
        }
        return release();
    }

    public boolean release() {
        if (((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFixSearchExtraView()) {
            destroyExtraView();
        }
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.spmLogger;
        if (iLivePlayerSpmLogger != null) {
            iLivePlayerSpmLogger.logCallStack("release");
        }
        if (getStopBarrier()) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger2 = this.spmLogger;
            if (iLivePlayerSpmLogger2 != null) {
                ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default(iLivePlayerSpmLogger2, "stop barrier enable! release failed!", null, false, 6, null);
            }
            return false;
        }
        if (interceptSharePlayerOperation(true)) {
            return false;
        }
        boolean a2 = this.stateMachine.a((Event) ZeusTransformUtils.preCheckCast(Event.Release.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        LivePlayerService.INSTANCE.destroyClient((ILivePlayerClient) ZeusTransformUtils.preCheckCast(this, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return a2;
    }

    private final boolean interceptSharePlayerOperation(boolean isRelease) {
        if (!((PlayerModularizationConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerModularizationConfig.class), PlayerModularizationConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableV2()) {
            return false;
        }
        Iterator<WeakReference<ILivePlayerClient.ISharePlayerController>> it = this.stopAndReleaseInterceptors.iterator();
        kotlin.jvm.internal.l.c(it, "stopAndReleaseInterceptors.iterator()");
        while (it.hasNext()) {
            WeakReference<ILivePlayerClient.ISharePlayerController> next = it.next();
            kotlin.jvm.internal.l.c(next, "iterator.next()");
            WeakReference weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(next, WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (weakReference.get() == null) {
                it.remove();
            } else {
                ILivePlayerClient.ISharePlayerController iSharePlayerController = (ILivePlayerClient.ISharePlayerController) ZeusTransformUtils.preCheckCast(weakReference.get(), ILivePlayerClient.ISharePlayerController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (iSharePlayerController != null) {
                    kotlin.jvm.internal.l.c(iSharePlayerController, "interceptorRef.get() ?: continue");
                    if (iSharePlayerController.interceptStopOrRelease(isRelease)) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public void mute() {
        ILivePlayerSpmLogger iLivePlayerSpmLogger;
        com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new h(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
        if (isMute() || (iLivePlayerSpmLogger = this.spmLogger) == null) {
            return;
        }
        iLivePlayerSpmLogger.logCallStack("mute");
    }

    public void unmute() {
        ILivePlayerSpmLogger iLivePlayerSpmLogger;
        com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new aa(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
        if (!isMute() || (iLivePlayerSpmLogger = this.spmLogger) == null) {
            return;
        }
        iLivePlayerSpmLogger.logCallStack("unmute");
    }

    public void blur() {
        com.bytedance.android.livesdk.player.utils.c.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 7, null);
        this.playerContext.e(true);
    }

    public void unblur() {
        com.bytedance.android.livesdk.player.utils.c.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new z(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 7, null);
        this.playerContext.e(false);
    }

    public void setProcessAudioAddr(long audioAddr) {
        com.bytedance.android.livesdk.player.utils.c.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new y(audioAddr), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 7, null);
        this.playerContext.a(Long.valueOf(audioAddr));
    }

    public boolean isMute() {
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.playerContext.getC().l().getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void onForeground() {
        LiveRequest a2;
        if (((PlayerModularizationConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerModularizationConfig.class), PlayerModularizationConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableV2() && (a2 = this.playerContext.getA()) != null) {
            a2.setInBackground(false);
        }
        this.stateMachine.a((Event) ZeusTransformUtils.preCheckCast(Event.Foreground.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void onBackground() {
        this.stateMachine.a((Event) ZeusTransformUtils.preCheckCast(Event.Background.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public boolean preCreateSurface(Context activity) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(activity, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(context, "activity");
        this.stateMachine.a((Event) ZeusTransformUtils.preCheckCast(new Event.Prepare.PreCreateSurface(context), Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return this.playerContext.getK();
    }

    public kotlin.n<Integer, Integer> getVideoSize() {
        Point v2;
        kotlin.n<Integer, Integer> a2;
        if (isVrLive()) {
            return kotlin.t.a(Integer.valueOf(com.bytedance.android.live.core.utils.an.b()), Integer.valueOf(com.bytedance.android.live.core.utils.an.a()));
        }
        ITTLivePlayer j2 = this.playerContext.getJ();
        return (j2 == null || (v2 = j2.v()) == null || (a2 = kotlin.t.a(Integer.valueOf(v2.x), Integer.valueOf(v2.y))) == null) ? kotlin.t.a(0, 0) : a2;
    }

    public void setVideoSize(kotlin.n<Integer, Integer> nVar) {
        kotlin.jvm.internal.l.e(nVar, "value");
        if (isVrLive()) {
            this.videoSize = kotlin.t.a(Integer.valueOf(com.bytedance.android.live.core.utils.an.b()), Integer.valueOf(com.bytedance.android.live.core.utils.an.a()));
        } else {
            this.videoSize = nVar;
        }
        IRenderView a2 = this.playerContext.getA();
        if (a2 != null) {
            a2.setVideoSize(((Number) ZeusTransformUtils.preCheckCast(this.videoSize.a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), ((Number) ZeusTransformUtils.preCheckCast(this.videoSize.b(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
        }
    }

    public long getAudioLostFocusTime() {
        IPlayerAudioFocusController b2 = this.playerContext.getB();
        if (b2 != null) {
            return b2.getC();
        }
        return -1L;
    }

    public void setPlayerVolume(float volume) {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            j2.b(volume);
        }
    }

    public float curPlayerVolume() {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            return j2.i();
        }
        return 1.0f;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void markStart() {
        ILivePlayerVqosLogger vqosLogger;
        LivePlayerLogger livePlayerLogger = this.livePlayerLogger;
        if (livePlayerLogger == null || (vqosLogger = livePlayerLogger.vqosLogger()) == null) {
            return;
        }
        vqosLogger.markStart();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void resetMark() {
        ILivePlayerVqosLogger vqosLogger;
        LivePlayerLogger livePlayerLogger = this.livePlayerLogger;
        if (livePlayerLogger == null || (vqosLogger = livePlayerLogger.vqosLogger()) == null) {
            return;
        }
        vqosLogger.resetMark();
    }

    public Bitmap getBitmap() {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            return j2.h();
        }
        return null;
    }

    public void getBitmap(Function1<? super Bitmap, kotlin.ab> callback) {
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(callback, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(function1, "callback");
        if (ZeusTransformUtils.instanceOf(getRenderView(), SurfaceView.class) && Build.VERSION.SDK_INT >= 24) {
            IRenderView renderView = getRenderView();
            Objects.requireNonNull(renderView, "null cannot be cast to non-null type android.view.SurfaceView");
            SurfaceView surfaceView = (SurfaceView) ZeusTransformUtils.preCheckCast(renderView, SurfaceView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SurfaceHolder holder = surfaceView.getHolder();
            if (holder != null && holder.getSurface() != null) {
                Surface surface = holder.getSurface();
                kotlin.jvm.internal.l.c(surface, "surfaceHolder.surface");
                if (surface.isValid()) {
                    int width = surfaceView.getWidth();
                    int height = surfaceView.getHeight();
                    if (width <= 0 || height <= 0) {
                        return;
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    PixelCopy.request(holder.getSurface(), createBitmap, (PixelCopy.OnPixelCopyFinishedListener) ZeusTransformUtils.preCheckCast(new g(function1, createBitmap), PixelCopy.OnPixelCopyFinishedListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.bytedance.android.livesdk.player.utils.c.a());
                    return;
                }
            }
            IRenderView renderView2 = getRenderView();
            if (!ZeusTransformUtils.instanceOf(renderView2, TextureView.class)) {
                renderView2 = null;
            }
            TextureView textureView = (TextureView) ZeusTransformUtils.preCheckCast(renderView2, TextureView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            function1.invoke(textureView != null ? textureView.getBitmap() : null);
            return;
        }
        IRenderView renderView3 = getRenderView();
        if (!ZeusTransformUtils.instanceOf(renderView3, TextureView.class)) {
            renderView3 = null;
        }
        TextureView textureView2 = (TextureView) ZeusTransformUtils.preCheckCast(renderView3, TextureView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        function1.invoke(textureView2 != null ? textureView2.getBitmap() : null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "onPixelCopyFinished"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g implements PixelCopy.OnPixelCopyFinishedListener {
        final /* synthetic */ Function1 a;
        final /* synthetic */ Bitmap b;

        g(Function1 function1, Bitmap bitmap) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = bitmap;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public final void onPixelCopyFinished(int i) {
            this.a.invoke(this.b);
        }
    }

    /* renamed from: context, reason: from getter */
    public LivePlayerClientContext getOuterPlayerContext() {
        return this.outerPlayerContext;
    }

    private final void updateRequest(LiveRequest request) {
        LivePlayerContext livePlayerContext = this.playerContext;
        livePlayerContext.a(request);
        livePlayerContext.a((IPlayerAudioFocusController) ZeusTransformUtils.preCheckCast(this.audioFocusController, IPlayerAudioFocusController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendStreamSwitchLogToSlardar(JSONObject object) {
        String optString;
        String str;
        String str2;
        String str3;
        String legacySdkParams;
        if (object == null || (optString = object.optString("cdn_play_url")) == null || kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || kotlin.jvm.internal.l.a(optString, "none")) {
            return;
        }
        if (kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(this.lastCdnUrl, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            this.lastCdnUrl = optString;
            return;
        }
        if (!kotlin.jvm.internal.l.a(this.lastCdnUrl, optString)) {
            LiveRequest a2 = this.playerContext.getA();
            String str4 = this.lastCdnUrl;
            if (a2 == null || (str = a2.getLegacyPullUrl()) == null) {
                str = "";
            }
            if (a2 == null || (str2 = a2.getStreamData()) == null) {
                str2 = "";
            }
            if (a2 == null || (str3 = a2.getResolution()) == null) {
                str3 = "";
            }
            com.bytedance.android.livesdk.player.u.a(object, str4, str, str2, str3, (a2 == null || (legacySdkParams = a2.getLegacySdkParams()) == null) ? "" : legacySdkParams);
        }
    }

    public JSONObject getStatsLog() {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 == null) {
            return null;
        }
        if (!(!ZeusTransformUtils.instanceOf(this.stateMachine.b(), State.Released.class))) {
            j2 = null;
        }
        if (j2 != null) {
            return j2.k();
        }
        return null;
    }

    public void onPrepared() {
        com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new p(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
    }

    public void onMonitorLog(JSONObject event, String tag) {
        if (event != null) {
            com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new o(event, tag), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
        }
    }

    public void onAbrSwitch(String new_resoultion) {
        com.bytedance.android.livesdk.player.utils.c.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new i(new_resoultion), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 7, null);
    }

    public void onCompletion() {
        com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new l(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
    }

    public void onSeiUpdate(String message) {
        com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new r(message), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
    }

    public void onBinarySeiUpdate(ByteBuffer buffer) {
        com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new k(buffer), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
    }

    public void onFirstFrame(boolean isFirstFrame) {
        com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new n(isFirstFrame), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public ILivePlayerSharedDataManager sharedDataManager() {
        return (ILivePlayerSharedDataManager) ZeusTransformUtils.preCheckCast(this.sharedDataManager, ILivePlayerSharedDataManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void onVideoSizeChanged(int width, int height) {
        com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new w(width, height), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public boolean isVrLive() {
        LiveStreamData t2 = this.playerContext.getT();
        return t2 != null && t2.b();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.l.e(event, Api.KEY_V1);
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            iLivePlayerVRController.onTouchEvent(event);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void setVrDirectMode(int mode) {
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            iLivePlayerVRController.setVrDirectMode(mode);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void vrWatchMode(int mode) {
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            iLivePlayerVRController.vrWatchMode(mode);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void onHeadPoseUpdate(float quatX, float quatY, float quatZ, float quatW, float posX, float posY, float posZ) {
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            iLivePlayerVRController.onHeadPoseUpdate(quatX, quatY, quatZ, quatW, posX, posY, posZ);
        }
    }

    public void onResolutionDegrade(String resolution) {
        com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new q(resolution), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
    }

    public void onError(com.ss.videoarch.a.a_.a aVar) {
        String obj;
        String str;
        if (aVar != null) {
            String str2 = aVar.a != 0 ? "prepare_failed" : "media_error";
            Map b2 = kotlin.collections.ak.b(new kotlin.n[]{kotlin.t.a("error_code", String.valueOf(aVar.a)), kotlin.t.a("error_description", str2)});
            Map map = aVar.b;
            if (map != null) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Object key = entry.getKey();
                    if (key != null && (obj = key.toString()) != null) {
                        Object value = entry.getValue();
                        if (value == null || (str = value.toString()) == null) {
                            str = "";
                        }
                        b2.put(obj, str);
                    }
                }
            }
            com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new m(aVar, str2, PlayerGsonHelper.a.a().toJson(b2)), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
        }
    }

    public void onStallStart() {
        com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new t(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
    }

    public void onStallEnd() {
        com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new s(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
    }

    public void onVideoRenderStall(int stallTime) {
        com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new v(stallTime), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
    }

    public void onAudioRenderStall(int stallTime) {
        com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new j(stallTime), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
    }

    public void onTextureRenderDrawFrame(Surface renderSurface) {
        if (this.mFrameCallback != null) {
            com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new u(renderSurface), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
        }
    }

    private final String requestStatsLog(LiveRequest request, boolean isSameStream) {
        kotlin.n[] nVarArr = new kotlin.n[4];
        nVarArr[0] = kotlin.t.a("状态", this.stateMachine.b().toString());
        nVarArr[1] = kotlin.t.a("同流", String.valueOf(isSameStream));
        ITTLivePlayer j2 = this.playerContext.getJ();
        nVarArr[2] = kotlin.t.a("播放中", String.valueOf(j2 != null ? j2.r() : false));
        nVarArr[3] = kotlin.t.a("共享播放器", String.valueOf(request.getSharePlayer()));
        String jSONObject = new JSONObject(kotlin.collections.ak.a(nVarArr)).toString(4);
        kotlin.jvm.internal.l.c(jSONObject, "JSONObject(mapOf(\"状态\" to….toString())).toString(4)");
        return jSONObject;
    }

    public void onReportALog(int logLevel, String info) {
        ILivePlayerALogger alog;
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        if (hostService == null || (alog = hostService.alog()) == null) {
            return;
        }
        alog.d("ttlive_player_sdk", info);
    }

    public void disableVideoRender(boolean disableVideoRender) {
        log$default(this, "disableVideoRender() " + disableVideoRender, null, 2, null);
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            j2.b(disableVideoRender);
        }
    }

    public void setImageLayout(@ITTLivePlayer.ImageLayout int layout) {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            j2.c(layout);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void clearObservers() {
        LifecycleRegistry v2 = this.playerContext.getV();
        if (v2.getCurrentState() != Lifecycle.State.INITIALIZED) {
            v2.markState(Lifecycle.State.DESTROYED);
        }
        v2.markState(Lifecycle.State.RESUMED);
    }

    public Map<String, String> getLiveStreamBaseInfo() {
        if (this.playerContext.getJ() == null) {
            return this.playerContext.m();
        }
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            return j2.p();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void log$default(LivePlayerClient livePlayerClient, String str, HashMap hashMap, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
        if ((i2 & 2) != 0) {
            hashMap = (HashMap) ZeusTransformUtils.preCheckCast((Object) null, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        livePlayerClient.log(str, hashMap);
    }

    public final void log(String msg, HashMap<String, Object> extras) {
        kotlin.jvm.internal.l.e(msg, "msg");
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.spmLogger;
        if (iLivePlayerSpmLogger != null) {
            ILivePlayerSpmLogger.DefaultImpls.logPlayerClient$default(iLivePlayerSpmLogger, msg, extras, false, null, 12, null);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    /* renamed from: logger, reason: from getter */
    public IPlayerLogger getLivePlayerOuterLogger() {
        return this.livePlayerOuterLogger;
    }

    public State getCurrentState() {
        return this.stateMachine.b();
    }

    public void saveFrame(Function1<? super Bitmap, kotlin.ab> callback) {
        Function1<? super Bitmap, kotlin.ab> function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(callback, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(function1, "callback");
        if (((PlayerSurfaceRenderConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerSurfaceRenderConfig.class), PlayerSurfaceRenderConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHasSurfaceRender()) {
            getBitmap(function1);
            return;
        }
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            j2.a((Function1<? super Bitmap, kotlin.ab>) ZeusTransformUtils.preCheckCast(new x(this, function1), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public void saveByteBuffer(Bundle bundle, VideoSurface.SaveFrameCallback callback) {
        VideoSurface.SaveFrameCallback saveFrameCallback = (VideoSurface.SaveFrameCallback) ZeusTransformUtils.wrapperContextForParams(callback, VideoSurface.SaveFrameCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(bundle, "bundle");
        kotlin.jvm.internal.l.e(saveFrameCallback, "callback");
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            j2.a(bundle, saveFrameCallback);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public IPlayerBusinessManager businessManager() {
        return (IPlayerBusinessManager) ZeusTransformUtils.preCheckCast(this.businessManager, IPlayerBusinessManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void pause() {
        this.stateMachine.a((Event) ZeusTransformUtils.preCheckCast(Event.Pause.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void resume() {
        this.stateMachine.a((Event) ZeusTransformUtils.preCheckCast(new Event.Start(false, 1, null), Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void seekBy(int shift) {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            j2.a(shift);
        }
        this.stateMachine.a((Event) ZeusTransformUtils.preCheckCast(Event.Prepare.Reset.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public int getVoiceDB() {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            return j2.q();
        }
        return 0;
    }

    public Surface getPlayerSurface() {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            return j2.l();
        }
        return null;
    }

    public Surface getViewSurface() {
        return this.playerContext.getZ();
    }

    public SurfaceTexture getViewSurfaceTexture() {
        return this.playerContext.getY();
    }

    public String getLivePlayerState() {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            return j2.m();
        }
        return null;
    }

    public String getPlayerState() {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            return j2.n();
        }
        return null;
    }

    public JSONObject getFirstFrameBlockInfo() {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            return j2.o();
        }
        return null;
    }

    public void clipRenderViewVertical(int topOffset, int bottomOffset) {
        IRenderView renderView;
        View selfView;
        Rect rect;
        if (Build.VERSION.SDK_INT < 18 || (renderView = getRenderView()) == null || (selfView = renderView.getSelfView()) == null) {
            return;
        }
        Rect clipBounds = selfView.getClipBounds();
        if (topOffset == -1) {
            topOffset = clipBounds != null ? clipBounds.top : 0;
        }
        if (bottomOffset == -1) {
            bottomOffset = clipBounds != null ? selfView.getMeasuredHeight() - clipBounds.bottom : 0;
        }
        if (topOffset == 0 && bottomOffset == 0) {
            rect = null;
        } else if (topOffset + bottomOffset >= selfView.getHeight()) {
            rect = new Rect();
            rect.left = 0;
            rect.top = selfView.getHeight();
            rect.right = selfView.getWidth();
            rect.bottom = rect.top;
            kotlin.ab abVar = kotlin.ab.a;
        } else {
            Rect rect2 = new Rect();
            rect2.left = 0;
            rect2.top = topOffset;
            rect2.right = selfView.getWidth();
            rect2.bottom = selfView.getHeight() - bottomOffset;
            kotlin.ab abVar2 = kotlin.ab.a;
            rect = rect2;
        }
        selfView.setClipBounds(rect);
    }

    public void setDsr(boolean enable) {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            j2.e(enable);
        }
    }

    public boolean isSrUsed() {
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            return j2.j();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setFrameCallback(IFrameCallback frameCallback) {
        this.mFrameCallback = (IFrameCallback) ZeusTransformUtils.wrapperContextForParams(frameCallback, IFrameCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public boolean isRtsStream() {
        String streamData;
        LiveRequest a2 = this.playerContext.getA();
        if (a2 == null || (streamData = a2.getStreamData()) == null) {
            return false;
        }
        return kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(streamData, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast("EnableRtsSDK", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, 2, (Object) null);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void addSharePlayerController(ILivePlayerClient.ISharePlayerController interceptor) {
        ILivePlayerClient.ISharePlayerController iSharePlayerController = (ILivePlayerClient.ISharePlayerController) ZeusTransformUtils.wrapperContextForParams(interceptor, ILivePlayerClient.ISharePlayerController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(iSharePlayerController, "interceptor");
        this.stopAndReleaseInterceptors.add(new WeakReference<>(iSharePlayerController));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void removeSharePlayerController(ILivePlayerClient.ISharePlayerController intercept) {
        ILivePlayerClient.ISharePlayerController iSharePlayerController = (ILivePlayerClient.ISharePlayerController) ZeusTransformUtils.wrapperContextForParams(intercept, ILivePlayerClient.ISharePlayerController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(iSharePlayerController, "intercept");
        WeakReference weakReference = (WeakReference) ZeusTransformUtils.preCheckCast((Object) null, WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.stopAndReleaseInterceptors, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            WeakReference weakReference2 = (WeakReference) ZeusTransformUtils.preCheckCast(it.next(), WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (kotlin.jvm.internal.l.a((ILivePlayerClient.ISharePlayerController) ZeusTransformUtils.preCheckCast(weakReference2.get(), ILivePlayerClient.ISharePlayerController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), iSharePlayerController)) {
                weakReference = weakReference2;
            }
        }
        if (weakReference != null) {
            this.stopAndReleaseInterceptors.remove(weakReference);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setUseScene(ILivePlayerScene scene) {
        kotlin.jvm.internal.l.e(scene, "scene");
        this.outerPlayerContext.setUseScene(scene);
    }

    public String identifier() {
        return this.identifier;
    }

    public void updateIdentifier(String newIdentifier) {
        kotlin.jvm.internal.l.e(newIdentifier, "newIdentifier");
        this.identifier = newIdentifier;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public void cropRenderView(float x2, float y2, float width, float height, int type) {
        LivePlayerExtraView extraView;
        PlayerExtraViewConfig config;
        log$default(this, "cropMainRenderView, [x: " + x2 + ", y: " + y2 + ", width: " + width + ", hight: " + height + "], type: " + type, null, 2, null);
        ITTLivePlayer j2 = this.playerContext.getJ();
        if (j2 != null) {
            j2.a(x2, y2, width, height, type);
        }
        if (type == 0) {
            int floatValue = (int) (width * ((Number) ZeusTransformUtils.preCheckCast(getVideoSize().a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue());
            int floatValue2 = (int) (height * ((Number) ZeusTransformUtils.preCheckCast(getVideoSize().b(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue());
            setVideoSize(kotlin.t.a(Integer.valueOf(floatValue), Integer.valueOf(floatValue2)));
            this.playerContext.getC().c().a((PlayerLoggerNextLiveData<kotlin.n<Integer, Integer>>) kotlin.t.a(Integer.valueOf(floatValue), Integer.valueOf(floatValue2)), "LivePlayerClient cropRenderView");
            return;
        }
        if (type != 1 || (extraView = getExtraView()) == null || (config = extraView.getConfig()) == null) {
            return;
        }
        config.setX(x2);
        config.setY(y2);
        config.setWidth(width);
        config.setHeight(height);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public LivePlayerExtraView createExtraView(PlayerExtraViewConfig config, LivePlayerExtraView.Listener listener, boolean useSurfaceView) {
        View view;
        View selfView;
        LivePlayerExtraView.Listener listener2 = (LivePlayerExtraView.Listener) ZeusTransformUtils.wrapperContextForParams(listener, LivePlayerExtraView.Listener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(config, MetadataParser.ParserState.START_CONFIG);
        if (this.playerContext.getB() != null) {
            LivePlayerExtraView b2 = this.playerContext.getB();
            kotlin.jvm.internal.l.a(b2);
            return b2;
        }
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        if (hostService != null && hostService.isPad()) {
            return null;
        }
        log$default(this, "createExtraRenderView, [x: " + config.getX() + ", y: " + config.getY() + ", width: " + config.getWidth() + ", hight: " + config.getHeight() + ']', null, 2, null);
        LivePlayerContext livePlayerContext = this.playerContext;
        livePlayerContext.a(config);
        livePlayerContext.a(listener2);
        Function0 function0 = (Function0) ZeusTransformUtils.preCheckCast(new f(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (useSurfaceView) {
            e eVar = new e(this, function0, config, listener2);
            this.playerContext.b((SurfaceHolder.Callback) ZeusTransformUtils.preCheckCast(eVar, SurfaceHolder.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            SurfaceView surfaceView = new SurfaceView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            SurfaceHolder holder = surfaceView.getHolder();
            kotlin.jvm.internal.l.c(holder, "holder");
            if (holder.getSurface() != null) {
                SurfaceHolder holder2 = surfaceView.getHolder();
                kotlin.jvm.internal.l.c(holder2, "holder");
                Surface surface = holder2.getSurface();
                kotlin.jvm.internal.l.c(surface, "holder.surface");
                if (surface.isValid()) {
                    function0.invoke();
                }
            }
            surfaceView.getHolder().removeCallback((SurfaceHolder.Callback) ZeusTransformUtils.preCheckCast(eVar, SurfaceHolder.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            surfaceView.getHolder().addCallback((SurfaceHolder.Callback) ZeusTransformUtils.preCheckCast(eVar, SurfaceHolder.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            view = (View) ZeusTransformUtils.preCheckCast(surfaceView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            TextureView textureView = new TextureView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            textureView.setSurfaceTextureListener((TextureView.SurfaceTextureListener) ZeusTransformUtils.preCheckCast(new c(this, listener2, config), TextureView.SurfaceTextureListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (Build.VERSION.SDK_INT >= 21) {
                textureView.setOutlineProvider((ViewOutlineProvider) ZeusTransformUtils.preCheckCast(new d(), ViewOutlineProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                textureView.setClipToOutline(true);
            }
            view = (View) ZeusTransformUtils.preCheckCast(textureView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        this.playerContext.a(view);
        LivePlayerExtraView livePlayerExtraView = new LivePlayerExtraView(config, view);
        this.playerContext.a(livePlayerExtraView);
        livePlayerExtraView.bindToMainRenderView(getRenderView());
        livePlayerExtraView.setLogger(getLivePlayerOuterLogger());
        if (listener2 != null) {
            listener2.onCreate();
        }
        IRenderView renderView = getRenderView();
        ViewParent parent = renderView != null ? renderView.getParent() : null;
        AbsLivePlayerView absLivePlayerView = (AbsLivePlayerView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent, AbsLivePlayerView.class) ? parent : null, AbsLivePlayerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (absLivePlayerView != null) {
            absLivePlayerView.addView(view);
        }
        com.bytedance.android.livesdk.player.utils.c.c(view, 1);
        com.bytedance.android.livesdk.player.utils.c.a(view, config.getViewWidth());
        com.bytedance.android.livesdk.player.utils.c.b(view, config.getViewHeight());
        IRenderView renderView2 = getRenderView();
        com.bytedance.android.livesdk.player.utils.c.d(view, config.getRelativeTopMargin() + ((renderView2 == null || (selfView = renderView2.getSelfView()) == null) ? 0 : selfView.getBottom()));
        return livePlayerExtraView;
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/livesdk/player/LivePlayerClient$createExtraView$extraRenderView$callback$1", "Landroid/view/SurfaceHolder$Callback;", "surfaceChanged", "", "holder", "Landroid/view/SurfaceHolder;", "format", "", "width", "height", "surfaceCreated", "surfaceDestroyed", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements SurfaceHolder.Callback {
        final /* synthetic */ LivePlayerClient a;
        final /* synthetic */ Function0 b;
        final /* synthetic */ PlayerExtraViewConfig c;
        final /* synthetic */ LivePlayerExtraView.Listener d;

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        }

        e(LivePlayerClient livePlayerClient, Function0 function0, PlayerExtraViewConfig playerExtraViewConfig, LivePlayerExtraView.Listener listener) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LivePlayerExtraView.Listener listener2 = (LivePlayerExtraView.Listener) ZeusTransformUtils.wrapperContextForParams(listener, LivePlayerExtraView.Listener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = livePlayerClient;
            this.b = function02;
            this.c = playerExtraViewConfig;
            this.d = listener2;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder holder) {
            SurfaceHolder surfaceHolder = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(holder, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LivePlayerClient.log$default(this.a, "Extra SurfaceView's SurfaceHolder is created", null, 2, null);
            this.b.invoke();
            this.a.getPlayerContext().b(surfaceHolder);
            ITTLivePlayer j = this.a.getPlayerContext().getJ();
            if (j != null) {
                j.b(surfaceHolder);
            }
            ITTLivePlayer j2 = this.a.getPlayerContext().getJ();
            if (j2 != null) {
                j2.a(this.c.getX(), this.c.getY(), this.c.getWidth(), this.c.getHeight(), 1);
            }
            LivePlayerExtraView.Listener listener = this.d;
            if (listener != null) {
                listener.onAvailable();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder holder) {
            SurfaceHolder surfaceHolder = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(holder, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LivePlayerClient.log$default(this.a, "Extra SurfaceView's SurfaceHolder is destroyed", null, 2, null);
            if (kotlin.jvm.internal.l.a(this.a.getPlayerContext().getS(), surfaceHolder) && ZeusTransformUtils.instanceOf(this.a.getPlayerContext().getE(), SurfaceView.class)) {
                ITTLivePlayer j = this.a.getPlayerContext().getJ();
                if (j != null) {
                    j.b((SurfaceHolder) null);
                }
                this.a.getPlayerContext().a((SurfaceHolder) ZeusTransformUtils.preCheckCast((Object) null, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                LivePlayerExtraView.Listener listener = this.d;
                if (listener != null) {
                    listener.onUnavailable();
                }
            }
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\r¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/player/LivePlayerClient$createExtraView$extraRenderView$2$1", "Landroid/view/TextureView$SurfaceTextureListener;", "onSurfaceTextureAvailable", "", "st", "Landroid/graphics/SurfaceTexture;", "w", "", "h", "onSurfaceTextureDestroyed", "", "onSurfaceTextureSizeChanged", "onSurfaceTextureUpdated", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements TextureView.SurfaceTextureListener {
        final /* synthetic */ LivePlayerClient a;
        final /* synthetic */ LivePlayerExtraView.Listener b;
        final /* synthetic */ PlayerExtraViewConfig c;

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture st, int w, int h) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture st) {
        }

        c(LivePlayerClient livePlayerClient, LivePlayerExtraView.Listener listener, PlayerExtraViewConfig playerExtraViewConfig) {
            LivePlayerExtraView.Listener listener2 = (LivePlayerExtraView.Listener) ZeusTransformUtils.wrapperContextForParams(listener, LivePlayerExtraView.Listener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = livePlayerClient;
            this.b = listener2;
            this.c = playerExtraViewConfig;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture st) {
            boolean l = this.a.getPlayerContext().getL();
            LivePlayerClient.log$default(this.a, "Extra TextureView's SurfaceTexture is about to destroyed, should destroyed: " + l, null, 2, null);
            if (l) {
                ITTLivePlayer j = this.a.getPlayerContext().getJ();
                if (j != null) {
                    j.b((Surface) null);
                }
                this.a.getPlayerContext().a((Surface) ZeusTransformUtils.preCheckCast((Object) null, Surface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                LivePlayerExtraView.Listener listener = this.b;
                if (listener != null) {
                    listener.onUnavailable();
                }
            }
            return l;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture st, int w, int h) {
            LivePlayerClient.log$default(this.a, "Extra TextureView's SurfaceTexture is available", null, 2, null);
            Surface surface = new Surface(st);
            LivePlayerContext playerContext = this.a.getPlayerContext();
            Surface g = playerContext.getG();
            if (g != null) {
                g.release();
            }
            playerContext.a(st);
            playerContext.a(surface);
            ITTLivePlayer j = playerContext.getJ();
            if (j != null) {
                j.b(surface);
            }
            ITTLivePlayer j2 = playerContext.getJ();
            if (j2 != null) {
                j2.a(this.c.getX(), this.c.getY(), this.c.getWidth(), this.c.getHeight(), 1);
            }
            LivePlayerExtraView.Listener listener = this.b;
            if (listener != null) {
                listener.onAvailable();
            }
        }
    }

    /* compiled from: LivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/player/LivePlayerClient$createExtraView$extraRenderView$2$2", "Landroid/view/ViewOutlineProvider;", "getOutline", "", "view", "Landroid/view/View;", "outline", "Landroid/graphics/Outline;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends ViewOutlineProvider {
        d() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Rect rect = new Rect();
            if (view != null) {
                view.getGlobalVisibleRect(rect);
            }
            Rect rect2 = new Rect(0, 0, rect.right - rect.left, rect.bottom - rect.top);
            if (outline != null) {
                outline.setRoundRect(rect2, 15.0f);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public LivePlayerExtraView getExtraView() {
        return this.playerContext.getB();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public void destroyExtraView() {
        if (this.playerContext.getB() == null) {
            return;
        }
        LivePlayerExtraView extraView = getExtraView();
        if (extraView != null) {
            extraView.unBindToMainRenderView();
        }
        log$default(this, "destroyExtraRenderView", null, 2, null);
        View e2 = this.playerContext.getE();
        if (ZeusTransformUtils.instanceOf(e2, TextureView.class)) {
            View e3 = this.playerContext.getE();
            Objects.requireNonNull(e3, "null cannot be cast to non-null type android.view.TextureView");
            ((TextureView) ZeusTransformUtils.preCheckCast(e3, TextureView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setSurfaceTextureListener((TextureView.SurfaceTextureListener) ZeusTransformUtils.preCheckCast((Object) null, TextureView.SurfaceTextureListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            ITTLivePlayer j2 = this.playerContext.getJ();
            if (j2 != null) {
                j2.b((Surface) null);
            }
            SurfaceTexture f2 = this.playerContext.getF();
            if (f2 != null) {
                f2.release();
            }
            Surface g2 = this.playerContext.getG();
            if (g2 != null) {
                g2.release();
            }
            this.playerContext.a((SurfaceTexture) ZeusTransformUtils.preCheckCast((Object) null, SurfaceTexture.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.playerContext.a((Surface) ZeusTransformUtils.preCheckCast((Object) null, Surface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(e2, SurfaceView.class)) {
            SurfaceHolder.Callback i2 = this.playerContext.getI();
            if (i2 != null) {
                View e4 = this.playerContext.getE();
                Objects.requireNonNull(e4, "null cannot be cast to non-null type android.view.SurfaceView");
                ((SurfaceView) ZeusTransformUtils.preCheckCast(e4, SurfaceView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHolder().removeCallback(i2);
            }
            ITTLivePlayer j3 = this.playerContext.getJ();
            if (j3 != null) {
                j3.b((SurfaceHolder) null);
            }
            this.playerContext.b((SurfaceHolder.Callback) ZeusTransformUtils.preCheckCast((Object) null, SurfaceHolder.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.playerContext.b((SurfaceHolder) ZeusTransformUtils.preCheckCast((Object) null, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        LivePlayerExtraView.Listener d2 = this.playerContext.getD();
        if (d2 != null) {
            d2.onDestroyed();
        }
        IRenderView renderView = getRenderView();
        ViewParent parent = renderView != null ? renderView.getParent() : null;
        if (!ZeusTransformUtils.instanceOf(parent, AbsLivePlayerView.class)) {
            parent = null;
        }
        AbsLivePlayerView absLivePlayerView = (AbsLivePlayerView) ZeusTransformUtils.preCheckCast(parent, AbsLivePlayerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (absLivePlayerView != null) {
            absLivePlayerView.removeView(this.playerContext.getE());
        }
        this.playerContext.a((LivePlayerExtraView) ZeusTransformUtils.preCheckCast((Object) null, LivePlayerExtraView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.playerContext.a((LivePlayerExtraView.Listener) ZeusTransformUtils.preCheckCast((Object) null, LivePlayerExtraView.Listener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.playerContext.a((PlayerExtraViewConfig) ZeusTransformUtils.preCheckCast((Object) null, PlayerExtraViewConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.playerContext.a((View) ZeusTransformUtils.preCheckCast((Object) null, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
