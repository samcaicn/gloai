package com.bytedance.android.livesdk.preview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.api.callback_.EmptyCallbackWrapper;
import com.bytedance.android.live.base.api.outer.ILiveStatusListenerWrapper;
import com.bytedance.android.live.base.api.outer.IStandalonePreviewViewWrapper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.live.DislikeResult;
import com.bytedance.android.live.base.model.preview.DouyinLabelModel;
import com.bytedance.android.live.base.model.preview.PreviewAnchorModel;
import com.bytedance.android.live.base.model.preview.PreviewEndModel;
import com.bytedance.android.live.base.model.preview.PreviewTagModel;
import com.bytedance.android.live.base.model.preview.RoomGuideModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.data.a_.a_.a;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.live.api.DislikeApi;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.preview.audio.AudioLivePreviewManager;
import com.bytedance.android.livesdk.preview.c;
import com.bytedance.android.livesdk.preview.video.VideoTalkPreviewManager;
import com.bytedance.android.livesdk.provider.outer.LiveOpenApi;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdk.utils.bx;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.SpliceLabel;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider;
import com.bytedance.android.livesdkapi.feed.IPullable;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.lighten.loader.SmartImageView;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: StandalonePreviewCoverView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000À\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B/\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ,\u0010\u009a\u0001\u001a\u0002002\u0006\u0010G\u001a\u00020\r2\u0007\u0010\u009b\u0001\u001a\u00020\r2\u0007\u0010\u009c\u0001\u001a\u00020\r2\u0007\u0010\u009d\u0001\u001a\u00020\rH\u0002J\u001b\u0010\u009e\u0001\u001a\u0002002\u0007\u0010\u009f\u0001\u001a\u00020\r2\u0007\u0010\u009d\u0001\u001a\u00020\rH\u0002J\u0012\u0010 \u0001\u001a\u0002002\u0007\u0010¡\u0001\u001a\u00020-H\u0002J\u0012\u0010¢\u0001\u001a\u0002002\u0007\u0010£\u0001\u001a\u00020\rH\u0002J\t\u0010¤\u0001\u001a\u000200H\u0002J\t\u0010¥\u0001\u001a\u000200H\u0002J\u0012\u0010¦\u0001\u001a\u0002002\u0007\u0010§\u0001\u001a\u000206H\u0002J\t\u0010¨\u0001\u001a\u000200H\u0002J\u0010\u0010©\u0001\u001a\u0002002\u0007\u0010ª\u0001\u001a\u00020-J\u0012\u0010«\u0001\u001a\u0002002\u0007\u0010¬\u0001\u001a\u00020\rH\u0016J\t\u0010\u00ad\u0001\u001a\u000200H\u0002J\u0012\u0010®\u0001\u001a\u0002002\u0007\u0010¯\u0001\u001a\u00020-H\u0002J\u0012\u0010°\u0001\u001a\u0002002\u0007\u0010±\u0001\u001a\u00020\u0010H\u0002J\t\u0010²\u0001\u001a\u000200H\u0002J7\u0010³\u0001\u001a\u00030´\u00012\u0007\u0010µ\u0001\u001a\u00020\r2\u0007\u0010¶\u0001\u001a\u00020\r2\u0007\u0010·\u0001\u001a\u00020\r2\u0007\u0010¸\u0001\u001a\u00020\r2\u0007\u0010¹\u0001\u001a\u00020DH\u0002J\u0016\u0010º\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100»\u0001H\u0002J\t\u0010¼\u0001\u001a\u00020FH\u0002J\u0012\u0010½\u0001\u001a\u00020\u00102\u0007\u0010¾\u0001\u001a\u00020FH\u0002J\u0012\u0010¿\u0001\u001a\u00020\u00102\u0007\u0010¾\u0001\u001a\u00020FH\u0002J\u0007\u0010À\u0001\u001a\u00020\tJ\t\u0010Á\u0001\u001a\u00020FH\u0016J\t\u0010Â\u0001\u001a\u00020RH\u0016J\t\u0010Ã\u0001\u001a\u000200H\u0002J\t\u0010Ä\u0001\u001a\u000200H\u0002J\u0007\u0010Å\u0001\u001a\u00020-J\u0012\u0010Æ\u0001\u001a\u00020-2\u0007\u0010Ç\u0001\u001a\u00020\rH\u0016J\u0012\u0010È\u0001\u001a\u0002002\u0007\u0010É\u0001\u001a\u00020\u0010H\u0002J\t\u0010Ê\u0001\u001a\u000200H\u0002J\t\u0010Ë\u0001\u001a\u000200H\u0002J\u0012\u0010Ì\u0001\u001a\u0002002\u0007\u0010Í\u0001\u001a\u00020-H\u0002J\u0007\u0010Î\u0001\u001a\u000200J\t\u0010Ï\u0001\u001a\u000200H\u0002J\t\u0010Ð\u0001\u001a\u000200H\u0002J\u0012\u0010Ñ\u0001\u001a\u0002002\u0007\u0010Ò\u0001\u001a\u000206H\u0002J\t\u0010Ó\u0001\u001a\u000200H\u0002J\t\u0010Ô\u0001\u001a\u000200H\u0002J\t\u0010Õ\u0001\u001a\u000200H\u0002J\t\u0010Ö\u0001\u001a\u000200H\u0002J\t\u0010×\u0001\u001a\u000200H\u0002J\t\u0010Ø\u0001\u001a\u000200H\u0002J\u001f\u0010Ù\u0001\u001a\u0005\u0018\u00010Ú\u00012\b\u0010Û\u0001\u001a\u00030Ü\u00012\u0007\u0010Ý\u0001\u001a\u00020\rH\u0002J\u0012\u0010Þ\u0001\u001a\u0002002\u0007\u0010£\u0001\u001a\u00020\rH\u0016J\u001d\u0010ß\u0001\u001a\u0002002\u0006\u0010G\u001a\u00020\r2\n\u0010à\u0001\u001a\u0005\u0018\u00010´\u0001H\u0016J\t\u0010á\u0001\u001a\u000200H\u0016J\t\u0010â\u0001\u001a\u000200H\u0002J\u0015\u0010ã\u0001\u001a\u0002002\n\u0010ä\u0001\u001a\u0005\u0018\u00010å\u0001H\u0016J\u0007\u0010æ\u0001\u001a\u000200J-\u0010ç\u0001\u001a\u0002002\u0010\u0010è\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0010\u0018\u00010é\u00012\n\u0010ê\u0001\u001a\u0005\u0018\u00010ë\u0001H\u0016¢\u0006\u0003\u0010ì\u0001J\u001c\u0010í\u0001\u001a\u00020\r2\n\b\u0001\u0010î\u0001\u001a\u00030Ü\u00012\u0007\u0010ï\u0001\u001a\u00020\rJ\u0013\u0010ð\u0001\u001a\u0002002\b\u0010ñ\u0001\u001a\u00030ò\u0001H\u0002J\t\u0010ó\u0001\u001a\u000200H\u0016J\t\u0010ô\u0001\u001a\u000200H\u0002J\u0010\u0010õ\u0001\u001a\u0002002\u0007\u0010ö\u0001\u001a\u00020RJ\u0012\u0010÷\u0001\u001a\u0002002\t\u0010ø\u0001\u001a\u0004\u0018\u000102J\u0010\u0010ù\u0001\u001a\u0002002\u0007\u0010ú\u0001\u001a\u00020\tJ\u0014\u0010û\u0001\u001a\u0002002\t\u0010ü\u0001\u001a\u0004\u0018\u00010IH\u0016J\u0012\u0010ý\u0001\u001a\u0002002\u0007\u0010þ\u0001\u001a\u00020-H\u0016J\u0013\u0010ÿ\u0001\u001a\u0002002\n\u0010\u0080\u0002\u001a\u0005\u0018\u00010\u0081\u0002J\t\u0010\u0082\u0002\u001a\u000200H\u0016J\t\u0010\u0083\u0002\u001a\u000200H\u0002J\t\u0010\u0084\u0002\u001a\u000200H\u0002J\u0007\u0010\u0085\u0002\u001a\u000200J\t\u0010\u0086\u0002\u001a\u000200H\u0016J\u0010\u0010\u0086\u0002\u001a\u0002002\u0007\u0010Ò\u0001\u001a\u000206J\u0010\u0010\u0086\u0002\u001a\u0002002\u0007\u0010\u0087\u0002\u001a\u00020\u0010J\u0007\u0010\u0088\u0002\u001a\u000200J\t\u0010\u0089\u0002\u001a\u000200H\u0002J$\u0010\u008a\u0002\u001a\u000200*\u00020R2\u0015\u0010\u008b\u0002\u001a\u0010\u0012\u0005\u0012\u00030\u008d\u0002\u0012\u0004\u0012\u0002000\u008c\u0002H\u0002R\u0014\u0010\u000f\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0014\u0010\u001d\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012R\u0014\u0010\u001f\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0012R\u0014\u0010!\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0012R\u0014\u0010#\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0012R\u0014\u0010%\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0012R\u0014\u0010'\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0012R\u0014\u0010)\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0012R\u0010\u0010+\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010.\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010<\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u000e\u0010@\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010B\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020PX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010RX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020PX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010]\u001a\u0004\u0018\u00010^X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020PX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020PX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020iX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020kX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020kX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020kX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020kX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010t\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010u\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010v\u001a\u0004\u0018\u00010wX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020iX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020{X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010|\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010}\u001a\u0004\u0018\u000106X\u0084\u000e¢\u0006\u0010\n\u0000\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u000f\u0010\u0082\u0001\u001a\u00020iX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020FX\u0082D¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020kX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020kX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020kX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u008f\u0001\u001a\u00030\u0090\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0099\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u008e\u0002"}, d2 = {"Lcom/bytedance/android/livesdk/preview/StandalonePreviewCoverView;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/live/base/api/outer/IStandalonePreviewViewWrapper;", "Lcom/bytedance/android/livesdk/preview/IPreviewLinkCallback;", "Lcom/bytedance/android/live/liveinteract/api/data/sei/utils/IBaseLiveSeiHelpForHost$Callback;", "Lcom/bytedance/android/livesdk/preview/AutoEnterLiveManager$AutoEnterItem;", "context", "Landroid/content/Context;", "customArgs", "Landroid/os/Bundle;", "attr", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/os/Bundle;Landroid/util/AttributeSet;I)V", "AUTO_ENTER", "", "getAUTO_ENTER", "()Ljava/lang/String;", "BOTTOM_PADDING", "getBOTTOM_PADDING", "BUNDLE_KEY_PREF", "getBUNDLE_KEY_PREF", "FROM_DOUYIN_BG_COLOR", "getFROM_DOUYIN_BG_COLOR", "FROM_DOUYIN_BG_COLOR_V2", "getFROM_DOUYIN_BG_COLOR_V2", "FROM_DOUYIN_CORNER", "getFROM_DOUYIN_CORNER", "LIVE_EXTRA_TOP_MARGIN", "getLIVE_EXTRA_TOP_MARGIN", "LIVE_PREVIEW_IN_FULL_SCREEN", "getLIVE_PREVIEW_IN_FULL_SCREEN", "LIVE_TAG_BG_COLOR", "getLIVE_TAG_BG_COLOR", "LIVE_TAG_CORNER", "getLIVE_TAG_CORNER", "LIVE_TIP_TEXT_COLOR", "getLIVE_TIP_TEXT_COLOR", "SHOW_AVATAR", "getSHOW_AVATAR", "SMOOTH_ENTER", "getSMOOTH_ENTER", "adRawString", "canShowAvatar", "", "dislikeCallback", "Lkotlin/Function0;", "", "dynamicLabel", "Lcom/bytedance/android/livesdkapi/depend/model/live/LabelInfo;", "enterFromMerge", "enterMethod", "fakeRoomInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "fetchRoomDisposable", "Lio/reactivex/disposables/Disposable;", "guide_annim", "isFetchRoom", "isInLinkMode", "isPresenting", "()Z", "setPresenting", "(Z)V", "isRoomValid", "isSelfEvent", "lastList", "", "Lcom/bytedance/android/livesdkapi/model/SeiRegion;", "lastSeiUpdateTime", "", "linkCount", "liveStatusListener", "Lcom/bytedance/android/live/base/api/outer/ILiveStatusListenerWrapper;", "mAudioLiveManager", "Lcom/bytedance/android/livesdk/preview/audio/AudioLivePreviewManager;", "mAutoEnterTime", "mBottomContainer", "mCanAutoEnter", "mCoverView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mCustomBottomView", "Landroid/view/View;", "mDivideLineLeft", "mDivideLineRight", "mFullscreen", "mGradualBottomView", "mIsCountDownState", "mIsLeaveForInnerLive", "mIsLiveStateChange", "mIsMute", "mIvAutoEnterImage", "mLabel", "mListProvider", "Lcom/bytedance/android/livesdkapi/feed/ILiveRoomListProvider;", "mLiveAlive", "mLiveAnimContainer", "Landroid/widget/LinearLayout;", "mLiveExtraTopMargin", "mLiveHeadCoverView", "Lcom/bytedance/lighten/loader/SmartImageView;", "mLiveIcon", "mLiveIconBg", "mLiveIconContainer", "mLiveIconTagContainer", "Landroid/view/ViewGroup;", "mLiveIconTxt", "Landroid/widget/TextView;", "mLiveLabel", "mLivePlayingAnimView", "Lcom/airbnb/lottie/LottieAnimationView;", "mLiveTips", "mLlLiveBottomContainer", "mLlTipsContainer", "mLogAutoEnterShow", "mNameTxt", "mOpenRoomId", "mOuterRequestId", "mPlayerView", "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerView;", "mPlayerViewContainer", "mQueryInterval", "mRlAutoEnterContainer", "Landroid/widget/RelativeLayout;", "mRoomArgs", "mRoomStruct", "getMRoomStruct", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoomStruct", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "mRootView", "mSaveHeight", "mSaveWidth", "mSeiUpdateTimeoutMs", "mSmoothEnterEnable", "mStartCheckTime", "mStartPlayTime", "mStartShowTime", "mTipAnimatorSet", "Landroid/animation/AnimatorSet;", "mTitleTxt", "mTvAutoEnterCancel", "mTvAutoEnterTip", "mVideoTalkPreviewManager", "Lcom/bytedance/android/livesdk/preview/video/VideoTalkPreviewManager;", "mViewDivideLine", "needShowWhenRoomReady", "needStreamWhenRoomReady", "playerClient", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "previewTagModel", "Lcom/bytedance/android/live/base/model/preview/PreviewTagModel;", "seiHelper", "Lcom/bytedance/android/live/liveinteract/api/utils/LiveSeiHelper;", "adjustLinkMode", "bottomMarginLow", "bottomMarginHigh", "height", "adjustLiveContainerSize", "width", "adjustTextureViewLink", "isLink", "animateTips", "seconds", "autoGuide", "bindData", "bindTitle", "roomStruct", "cancelAllTimer", "cancelAutoEnterGuide", "negative", "changeStateByVersion", "version", "checkLiveAlive", "enterRoom", "isAutoEnter", "fetchRoomData", "openRoomId", "fetchRoomList", "getBottom", "", "playerWidth", "playerHeight", "streamWidth", "streamHeight", "region", "getCommonLogMap", "", "getDurationTime", "getEnterFromMerge", "position", "getEnterMethod", "getExtra", "getRoomId", "getView", "handleCustomLayout", "initLiveTag", "isPlaying", "isVersionSupported", "ver", "loadWebpImage", "imageUrl", "logAudience", "logAutoEnter", "logAutoEnterGuideClicked", "isCancelClicked", "logAutoEnterGuideScrolled", "logAutoEnterGuideShow", "logDialogShow", "logDislikeClicked", "room", "logLiveDuration", "logLiveNotAlive", "logLiveShow", "logLiveStreamPlay", "logNewGuideClick", "logNewGuideShow", "makeCustomDrawable", "Landroid/graphics/drawable/GradientDrawable;", "radius", "", "color", "onCountDown", "onLinkUserCount", "seiLayout", "onOnlineListChangeBySei", "onRoomDataAvailable", "onSeiUpdated", "sei", "Lcom/bytedance/android/livesdkapi/model/SeiAppData;", "onShow", "onTalkStateUpdated", "ids", "", "isTalking", "", "([Ljava/lang/String;[Z)V", "packColor", "alpha", "rbg", "registerPlayerEvent", "owner", "Landroidx/lifecycle/LifecycleOwner;", "release", "resetGuideViews", "setCustomBottomView", "view", "setDynamicLabel", Api.COL_LABEL, "setExtra", "bundle", "setLiveStatusListener", "listener", "setMute", "isMute", "setOnDislikeCallback", "callback", "Lcom/bytedance/android/live/base/api/callback/EmptyCallbackWrapper;", "show", "showDislike", "startCheckLiveState", "stopPullStream", IPerformanceManager.MODULE_STREAM, "roomStr", "tryPullStream", "updateAGBWithAnim", "updateLayoutParam", "update", "Lkotlin/Function1;", "Landroid/view/ViewGroup$MarginLayoutParams;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.preview.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class StandalonePreviewCoverView extends FrameLayout implements IStandalonePreviewViewWrapper, a.a, c.a {
    private final View A;
    private final View B;
    private final LottieAnimationView C;
    private final LinearLayout D;
    private final TextView E;
    private final LinearLayout F;
    private final LinearLayout G;
    private final SmartImageView H;
    private final HSImageView I;
    private final TextView J;
    private final TextView K;
    private final View L;
    private final RelativeLayout M;
    private ILivePlayerClient N;
    private Room O;
    private boolean P;
    private com.bytedance.android.live.liveinteract.api.c_.f Q;
    private final AudioLivePreviewManager R;
    private final VideoTalkPreviewManager S;
    private boolean T;
    private long U;
    private long V;
    private boolean W;
    private boolean a;
    private boolean aA;
    private int aB;
    private boolean aC;
    private String aD;
    private String aE;
    private boolean aF;
    private boolean aG;
    private boolean aH;
    private Disposable aI;
    private ILiveStatusListenerWrapper aJ;
    private boolean aK;
    private List<? extends SeiRegion> aL;
    private int aM;
    private boolean aN;
    private AnimatorSet aO;
    private final Bundle aP;
    private int aa;
    private int ab;
    private boolean ac;
    private boolean ad;
    private Bundle ae;
    private LabelInfo af;
    private Function0<kotlin.ab> ag;
    private ILiveRoomListProvider ah;
    private String ai;
    private String aj;
    private View ak;
    private final String al;
    private final String am;
    private final String an;
    private final String ao;
    private final String ap;
    private final String aq;
    private final String ar;
    private final String as;
    private final String at;
    private final String au;
    private final String av;
    private final String aw;
    private final String ax;
    private boolean ay;
    private boolean az;
    private long b;
    private long c;
    private boolean d;
    private boolean e;
    private long f;
    private long g;
    private final long h;
    private String i;
    private String j;
    private PreviewTagModel k;
    private LabelInfo l;
    private final ViewGroup m;
    private final ViewGroup n;
    private LivePlayerView o;
    private final HSImageView p;
    private final TextView q;
    private final TextView r;
    private final FrameLayout s;
    private final View t;
    private final ViewGroup u;
    private final TextView v;
    private final HSImageView w;
    private final HSImageView x;
    private final LinearLayout y;
    private final TextView z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$ah */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ah implements ValueAnimator.AnimatorUpdateListener {
        public static final ah a = new ah();

        ah() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        }
    }

    public StandalonePreviewCoverView(Context context, Bundle bundle) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bundle, null, 0, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
    }

    private final void q() {
    }

    public final int a(float f2, int i2) {
        return (((int) (f2 * 255)) << 24) | (i2 & 16777215);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", PlayerMonitorEvent.LEVEL_ERROR, "", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$aa */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class aa<T> implements Observer<String> {
        aa() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(String str) {
            ILiveStatusListenerWrapper iLiveStatusListenerWrapper;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if ((charSequence == null || charSequence.length() == 0) || (iLiveStatusListenerWrapper = StandalonePreviewCoverView.this.aJ) == null) {
                return;
            }
            iLiveStatusListenerWrapper.onError(com.bytedance.android.livesdk.provider.outer.b.b(str, "IStandalonePreviewViewIStandalonePreviewView:playerMediaError", "play_error"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$resetGuideViews$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$ab */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ab extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ PreviewEndModel a;
        final /* synthetic */ StandalonePreviewCoverView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ab(PreviewEndModel previewEndModel, StandalonePreviewCoverView standalonePreviewCoverView) {
            super(1);
            this.a = previewEndModel;
            this.b = standalonePreviewCoverView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.leftMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.margin);
            marginLayoutParams.rightMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.margin);
        }
    }

    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$ac */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class ac extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ EmptyCallbackWrapper a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ac(EmptyCallbackWrapper emptyCallbackWrapper) {
            super(0);
            this.a = (EmptyCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(emptyCallbackWrapper, EmptyCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            EmptyCallbackWrapper emptyCallbackWrapper = this.a;
            if (emptyCallbackWrapper != null) {
                emptyCallbackWrapper.invoke();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$showDislike$1$dialog$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$ad */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ad extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        ad() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            Function0 function0 = StandalonePreviewCoverView.this.ag;
            if (function0 != null) {
            }
            StandalonePreviewCoverView.this.x();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/lifecycle/LifecycleOwner;", "invoke", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$stream$3$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$ae */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ae extends kotlin.jvm.internal.m implements Function1<LifecycleOwner, kotlin.ab> {
        ae() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LifecycleOwner) ZeusTransformUtils.preCheckCast(obj, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(LifecycleOwner lifecycleOwner) {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(lifecycleOwner2, "it");
            StandalonePreviewCoverView.a(StandalonePreviewCoverView.this, lifecycleOwner2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "aLong", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c<T> implements Consumer<Long> {
        public static final c a = new c();

        c() {
        }

        public final void a(long j) {
        }

        public /* synthetic */ void accept(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$bindData$1$1$1", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ PreviewAnchorModel a;
        final /* synthetic */ StandalonePreviewCoverView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(PreviewAnchorModel previewAnchorModel, StandalonePreviewCoverView standalonePreviewCoverView) {
            super(1);
            this.a = previewAnchorModel;
            this.b = standalonePreviewCoverView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.topMargin);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$bindData$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e extends kotlin.jvm.internal.m implements Function1<View, kotlin.ab> {
        e() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((View) ZeusTransformUtils.preCheckCast(obj, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(View view) {
            kotlin.jvm.internal.l.d(view, "it");
            StandalonePreviewCoverView.this.c(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$bindTitle$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ PreviewAnchorModel a;
        final /* synthetic */ StandalonePreviewCoverView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(PreviewAnchorModel previewAnchorModel, StandalonePreviewCoverView standalonePreviewCoverView) {
            super(1);
            this.a = previewAnchorModel;
            this.b = standalonePreviewCoverView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.topMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.bottomMargin);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class j<T> implements Consumer<com.bytedance.android.live.network.response.d<Room>> {
        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<Room> dVar) {
            kotlin.jvm.internal.l.d(dVar, "response");
            StandalonePreviewCoverView.this.aH = false;
            if (dVar.data != null) {
                StandalonePreviewCoverView.this.setMRoomStruct((Room) ZeusTransformUtils.preCheckCast(dVar.data, Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                StandalonePreviewCoverView.this.P = true;
                StandalonePreviewCoverView.this.e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class k<T> implements Consumer<Throwable> {
        k() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            StandalonePreviewCoverView.this.aH = false;
            if (th != null) {
                com.bytedance.android.livesdk.provider.outer.b a = com.bytedance.android.livesdk.provider.outer.b.a(th, "IStandalonePreviewView:fetchRoomData", "fetch_room");
                if (a.a == 30003 || a.a == 10011) {
                    StandalonePreviewCoverView.this.P = false;
                    ILiveStatusListenerWrapper iLiveStatusListenerWrapper = StandalonePreviewCoverView.this.aJ;
                    if (iLiveStatusListenerWrapper != null) {
                        iLiveStatusListenerWrapper.onRoomInvalid();
                    }
                }
                ILiveStatusListenerWrapper iLiveStatusListenerWrapper2 = StandalonePreviewCoverView.this.aJ;
                if (iLiveStatusListenerWrapper2 != null) {
                    iLiveStatusListenerWrapper2.onError(a.toString());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$handleCustomLayout$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class m extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ DouyinLabelModel a;
        final /* synthetic */ StandalonePreviewCoverView b;
        final /* synthetic */ GradientDrawable c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(DouyinLabelModel douyinLabelModel, StandalonePreviewCoverView standalonePreviewCoverView, GradientDrawable gradientDrawable) {
            super(1);
            this.a = douyinLabelModel;
            this.b = standalonePreviewCoverView;
            this.c = gradientDrawable;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.leftMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.leftMargin);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$handleCustomLayout$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class n extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ DouyinLabelModel a;
        final /* synthetic */ StandalonePreviewCoverView b;
        final /* synthetic */ GradientDrawable c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(DouyinLabelModel douyinLabelModel, StandalonePreviewCoverView standalonePreviewCoverView, GradientDrawable gradientDrawable) {
            super(1);
            this.a = douyinLabelModel;
            this.b = standalonePreviewCoverView;
            this.c = gradientDrawable;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.height = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.height);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$handleCustomLayout$2$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class o extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ RoomGuideModel a;
        final /* synthetic */ StandalonePreviewCoverView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(RoomGuideModel roomGuideModel, StandalonePreviewCoverView standalonePreviewCoverView) {
            super(1);
            this.a = roomGuideModel;
            this.b = standalonePreviewCoverView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.leftMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.buttonMargin);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$handleCustomLayout$2$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class p extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ RoomGuideModel a;
        final /* synthetic */ StandalonePreviewCoverView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(RoomGuideModel roomGuideModel, StandalonePreviewCoverView standalonePreviewCoverView) {
            super(1);
            this.a = roomGuideModel;
            this.b = standalonePreviewCoverView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.leftMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.iconMargin);
            marginLayoutParams.rightMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.rightMargin);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$handleCustomLayout$2$3"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class q extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ RoomGuideModel a;
        final /* synthetic */ StandalonePreviewCoverView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(RoomGuideModel roomGuideModel, StandalonePreviewCoverView standalonePreviewCoverView) {
            super(1);
            this.a = roomGuideModel;
            this.b = standalonePreviewCoverView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.height = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.height);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "t", "", "accept", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$logDialogShow$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class s<T> implements Consumer<Throwable> {
        s() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(StandalonePreviewCoverView.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/base/model/live/DislikeResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class t<T> implements Consumer<com.bytedance.android.live.network.response.d<DislikeResult>> {
        public static final t a = new t();

        t() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<DislikeResult> dVar) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_dislike_preview_success_douyin, "string", "ttlive_dislike_preview_success_douyin"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "size", "Lkotlin/Pair;", "", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class u<T> implements Observer<kotlin.n<? extends Integer, ? extends Integer>> {
        u() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((kotlin.n) ZeusTransformUtils.preCheckCast(obj, kotlin.n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(kotlin.n<Integer, Integer> nVar) {
            if (nVar != null) {
                StandalonePreviewCoverView.this.aa = ((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                StandalonePreviewCoverView.this.ab = ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                ILiveStatusListenerWrapper iLiveStatusListenerWrapper = StandalonePreviewCoverView.this.aJ;
                if (iLiveStatusListenerWrapper != null) {
                    iLiveStatusListenerWrapper.onVideoSizeChanged(((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                }
                StandalonePreviewCoverView.this.a(((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "data", "", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$v */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class v<T> implements Observer<String> {
        v() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(String str) {
            if (str != null) {
                com.bytedance.android.live.liveinteract.api.c_.f fVar = StandalonePreviewCoverView.this.Q;
                if (fVar != null) {
                    fVar.a(str);
                }
                if (System.currentTimeMillis() - StandalonePreviewCoverView.this.g > StandalonePreviewCoverView.this.h) {
                    com.bytedance.android.live.liveinteract.api.c_.f fVar2 = StandalonePreviewCoverView.this.Q;
                    if (fVar2 != null) {
                        fVar2.a();
                    }
                    StandalonePreviewCoverView.this.g = System.currentTimeMillis();
                }
                if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                    try {
                        if (!new JSONObject(str).has("app_data") && StandalonePreviewCoverView.this.aM > 0) {
                            StandalonePreviewCoverView.this.aM = 0;
                            StandalonePreviewCoverView standalonePreviewCoverView = StandalonePreviewCoverView.this;
                            standalonePreviewCoverView.a(standalonePreviewCoverView.aM, new int[]{0, 0, 0});
                        }
                    } catch (JSONException unused) {
                    }
                }
                StandalonePreviewCoverView.this.S.a(str);
                StandalonePreviewCoverView.this.R.a(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "playing", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$w */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class w<T> implements Observer<Boolean> {
        w() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            StandalonePreviewCoverView.this.c = System.currentTimeMillis();
            StandalonePreviewCoverView.this.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "prepared", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$x */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class x<T> implements Observer<Boolean> {
        x() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            LivePlayerView livePlayerView;
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            if (StandalonePreviewCoverView.this.getAd() && (livePlayerView = StandalonePreviewCoverView.this.o) != null) {
                livePlayerView.setVisibility(0);
            }
            ILiveStatusListenerWrapper iLiveStatusListenerWrapper = StandalonePreviewCoverView.this.aJ;
            if (iLiveStatusListenerWrapper != null) {
                iLiveStatusListenerWrapper.onPrepare();
            }
            StandalonePreviewCoverView standalonePreviewCoverView = StandalonePreviewCoverView.this;
            standalonePreviewCoverView.setMute(standalonePreviewCoverView.aK);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "complete", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$y */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class y<T> implements Observer<Boolean> {
        y() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            StandalonePreviewCoverView.this.ac = true;
            StandalonePreviewCoverView.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "first", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$z */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class z<T> implements Observer<Boolean> {
        z() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            ILiveStatusListenerWrapper iLiveStatusListenerWrapper;
            if ((!kotlin.jvm.internal.l.a(bool, true)) || (iLiveStatusListenerWrapper = StandalonePreviewCoverView.this.aJ) == null) {
                return;
            }
            iLiveStatusListenerWrapper.onFirstFrame();
        }
    }

    public static final /* synthetic */ void a(StandalonePreviewCoverView standalonePreviewCoverView, View view, Function1 function1) {
        standalonePreviewCoverView.a(view, (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static final /* synthetic */ void a(StandalonePreviewCoverView standalonePreviewCoverView, LifecycleOwner lifecycleOwner) {
        standalonePreviewCoverView.a((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public /* synthetic */ StandalonePreviewCoverView(Context context, Bundle bundle, AttributeSet attributeSet, int i2, int i3, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i3 & 2) != 0 ? new Bundle() : bundle, (i3 & 4) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public StandalonePreviewCoverView(android.content.Context r9, android.os.Bundle r10, android.util.AttributeSet r11, int r12) {
        /*
            Method dump skipped, instructions count: 1455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.preview.StandalonePreviewCoverView.<init>(android.content.Context, android.os.Bundle, android.util.AttributeSet, int):void");
    }

    /* renamed from: getMRoomStruct, reason: from getter */
    public final Room getO() {
        return this.O;
    }

    public final void setMRoomStruct(Room room) {
        this.O = room;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAd() {
        return this.ad;
    }

    public final void setPresenting(boolean z2) {
        this.ad = z2;
    }

    /* renamed from: getBUNDLE_KEY_PREF, reason: from getter */
    public final String getAl() {
        return this.al;
    }

    /* renamed from: getBOTTOM_PADDING, reason: from getter */
    public final String getAm() {
        return this.am;
    }

    /* renamed from: getSHOW_AVATAR, reason: from getter */
    public final String getAn() {
        return this.an;
    }

    /* renamed from: getAUTO_ENTER, reason: from getter */
    public final String getAo() {
        return this.ao;
    }

    /* renamed from: getSMOOTH_ENTER, reason: from getter */
    public final String getAp() {
        return this.ap;
    }

    /* renamed from: getLIVE_TIP_TEXT_COLOR, reason: from getter */
    public final String getAq() {
        return this.aq;
    }

    /* renamed from: getLIVE_TAG_CORNER, reason: from getter */
    public final String getAr() {
        return this.ar;
    }

    /* renamed from: getLIVE_TAG_BG_COLOR, reason: from getter */
    public final String getAs() {
        return this.as;
    }

    /* renamed from: getFROM_DOUYIN_CORNER, reason: from getter */
    public final String getAt() {
        return this.at;
    }

    /* renamed from: getFROM_DOUYIN_BG_COLOR, reason: from getter */
    public final String getAu() {
        return this.au;
    }

    /* renamed from: getFROM_DOUYIN_BG_COLOR_V2, reason: from getter */
    public final String getAv() {
        return this.av;
    }

    /* renamed from: getLIVE_EXTRA_TOP_MARGIN, reason: from getter */
    public final String getAw() {
        return this.aw;
    }

    /* renamed from: getLIVE_PREVIEW_IN_FULL_SCREEN, reason: from getter */
    public final String getAx() {
        return this.ax;
    }

    private final String a(long j2) {
        SettingKey settingKey = LiveConfigSettingKeys.ENTER_FROM_MERGE_BY_SCENE;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.ENTER_FROM_MERGE_BY_SCENE");
        String str = (String) ZeusTransformUtils.preCheckCast(((HashMap) ZeusTransformUtils.preCheckCast(settingKey.getValue(), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get("" + j2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            SettingKey settingKey2 = LiveConfigSettingKeys.ENTER_FROM_MERGE_BY_SCENE;
            kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.ENTER_FROM_MERGE_BY_SCENE");
            str = (String) ZeusTransformUtils.preCheckCast(((HashMap) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(Room.USER_FROM_TIMELINE), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return charSequence == null || charSequence.length() == 0 ? "homepage_hot" : str;
    }

    private final String b(long j2) {
        SettingKey settingKey = LiveConfigSettingKeys.ENTER_METHOD_BY_SCENE;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.ENTER_METHOD_BY_SCENE");
        String str = (String) ZeusTransformUtils.preCheckCast(((HashMap) ZeusTransformUtils.preCheckCast(settingKey.getValue(), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get("" + j2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            SettingKey settingKey2 = LiveConfigSettingKeys.ENTER_METHOD_BY_SCENE;
            kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.ENTER_METHOD_BY_SCENE");
            str = (String) ZeusTransformUtils.preCheckCast(((HashMap) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(Room.USER_FROM_TIMELINE), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return charSequence == null || charSequence.length() == 0 ? "live_3rd" : str;
    }

    private final void d() {
        if (this.aH) {
            return;
        }
        this.aH = true;
        if (ZeusTransformUtils.instanceOf(this.ah, IPullable.class)) {
            ILiveRoomListProvider iLiveRoomListProvider = this.ah;
            if (iLiveRoomListProvider == null) {
                throw new kotlin.u("null cannot be cast to non-null type com.bytedance.android.livesdkapi.feed.IPullable<kotlin.Int>");
            }
            ((IPullable) ZeusTransformUtils.preCheckCast(iLiveRoomListProvider, IPullable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).pullToRefresh((IPullable.IPullCallback) ZeusTransformUtils.preCheckCast(new l(), IPullable.IPullCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$fetchRoomList$1", "Lcom/bytedance/android/livesdkapi/feed/IPullable$IPullCallback;", "", LynxVideoManagerLite.EVENT_ON_ERROR, "", "t", "", "onSuccess", "result", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class l implements IPullable.IPullCallback<Integer> {
        l() {
        }

        @Override // com.bytedance.android.livesdkapi.feed.IPullable.IPullCallback
        public /* synthetic */ void onSuccess(Integer num) {
            a(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
        }

        public void a(int i) {
            StandalonePreviewCoverView.this.aH = false;
            if (i <= 0) {
                if (i == 0) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_no_more_live, "string", "ttlive_no_more_live"));
                    return;
                }
                return;
            }
            ILiveRoomListProvider iLiveRoomListProvider = StandalonePreviewCoverView.this.ah;
            List<Room> roomList = iLiveRoomListProvider != null ? iLiveRoomListProvider.getRoomList() : null;
            if (roomList == null || !(!((Collection) ZeusTransformUtils.preCheckCast(roomList, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty())) {
                return;
            }
            StandalonePreviewCoverView.this.setMRoomStruct((Room) ZeusTransformUtils.preCheckCast(roomList.get(0), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            StandalonePreviewCoverView.this.e();
        }

        @Override // com.bytedance.android.livesdkapi.feed.IPullable.IPullCallback
        public void onError(Throwable t) {
            kotlin.jvm.internal.l.d(t, "t");
            StandalonePreviewCoverView.this.aH = false;
            ILiveStatusListenerWrapper iLiveStatusListenerWrapper = StandalonePreviewCoverView.this.aJ;
            if (iLiveStatusListenerWrapper != null) {
                iLiveStatusListenerWrapper.onError(com.bytedance.android.livesdk.provider.outer.b.b(t, "IStandalonePreviewView:fetchRoomList", "fetch_room"));
            }
        }
    }

    private final void a(String str) {
        if (this.aH) {
            return;
        }
        this.aH = true;
        Disposable disposable = this.aI;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.aI = ((LiveOpenApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LiveOpenApi.class), LiveOpenApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRoomByOpenRoomId(str, "pre_enter").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new j(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new k(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        if (this.aG) {
            stream();
        }
        if (this.aF) {
            show();
        }
    }

    private final void f() {
        RoomGuideModel roomGuideModel;
        List urls;
        DouyinLabelModel douyinLabelModel;
        PreviewAnchorModel previewAnchorModel;
        Bundle bundle = this.aP;
        int intValue = (bundle != null ? Integer.valueOf(bundle.getInt(this.am, 0)) : null).intValue();
        if (intValue > 0) {
            UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(this.F, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), -3, -3, -3, intValue);
        }
        this.ay = this.aP.getBoolean(this.an, this.ay);
        this.az = this.aP.getBoolean(this.ao, this.az);
        String string = this.aP.getString(this.aq, "");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!(charSequence == null || charSequence.length() == 0)) {
            try {
                this.J.setTextColor(Color.parseColor(string));
            } catch (Exception unused) {
            }
        }
        Gson gson = GsonHelper.get();
        SettingKey settingKey = LiveConfigSettingKeys.LIVE_PREVIEW_LIVE_UI_CONFIG;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_PREVIEW_LIVE_UI_CONFIG");
        PreviewTagModel previewTagModel = (PreviewTagModel) ZeusTransformUtils.preCheckCast(gson.fromJson((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), PreviewTagModel.class), PreviewTagModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.k = previewTagModel;
        this.ay = (!this.ay || previewTagModel == null || (previewAnchorModel = previewTagModel.anchorModel) == null || previewAnchorModel.shouldHideAvatar) ? false : true;
        try {
            float f2 = this.aP.getFloat(this.at, -1.0f);
            String string2 = this.aP.getString(this.au, "");
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(string2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                string2 = this.aP.getString(this.av, "");
            }
            GradientDrawable b2 = b(f2, Color.parseColor(string2));
            PreviewTagModel previewTagModel2 = this.k;
            if (previewTagModel2 != null && (douyinLabelModel = previewTagModel2.douyinLabelModel) != null) {
                if (b2 != null) {
                    b2.setColor(Color.parseColor(douyinLabelModel.backgroundColor));
                }
                if (b2 != null) {
                    b2.setCornerRadius(UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), douyinLabelModel.cornerRadius));
                }
                if (b2 != null) {
                    b2.setStroke(douyinLabelModel.borderWidth, Color.parseColor(douyinLabelModel.borderColor));
                }
                a((View) ZeusTransformUtils.preCheckCast(this.E, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new m(douyinLabelModel, this, b2), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                this.E.setTextSize(douyinLabelModel.font);
                if (douyinLabelModel.fontMediumWight) {
                    this.E.setTypeface(Typeface.defaultFromStyle(1));
                }
                a((View) ZeusTransformUtils.preCheckCast(this.u, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new n(douyinLabelModel, this, b2), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (b2 != null) {
                this.E.setBackground((Drawable) ZeusTransformUtils.preCheckCast(b2, Drawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        } catch (Exception unused2) {
        }
        try {
            PreviewTagModel previewTagModel3 = this.k;
            if (previewTagModel3 != null && (roomGuideModel = previewTagModel3.roomGuideModel) != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), roomGuideModel.cornerRadius));
                gradientDrawable.setStroke((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), roomGuideModel.borderWidth), Color.parseColor("#33FFFFFF"));
                gradientDrawable.setColor(Color.parseColor("#00FFFFFF"));
                this.J.setTextSize(roomGuideModel.font);
                ImageModel imageModel = roomGuideModel.icon;
                if (imageModel != null && (urls = imageModel.getUrls()) != null && (!((Collection) ZeusTransformUtils.preCheckCast(urls, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty())) {
                    ImageModel imageModel2 = roomGuideModel.icon;
                    kotlin.jvm.internal.l.b(imageModel2, "icon");
                    Object obj = imageModel2.getUrls().get(0);
                    kotlin.jvm.internal.l.b(obj, "icon.urls[0]");
                    this.aE = (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                a((View) ZeusTransformUtils.preCheckCast(this.J, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new o(roomGuideModel, this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                a((View) ZeusTransformUtils.preCheckCast(this.G, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new p(roomGuideModel, this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                a((View) ZeusTransformUtils.preCheckCast(this.M, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new q(roomGuideModel, this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                this.M.setBackground((Drawable) ZeusTransformUtils.preCheckCast(gradientDrawable, Drawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        } catch (Exception unused3) {
        }
        PreviewTagModel previewTagModel4 = this.k;
        if (previewTagModel4 != null) {
            int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 12.0f);
            int dip2Px2 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), previewTagModel4.leftMargin);
            this.F.setPadding(dip2Px2, dip2Px, dip2Px2, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), previewTagModel4.bottomMargin));
        }
        PreviewTagModel previewTagModel5 = this.k;
        if (previewTagModel5 != null) {
            PreviewAnchorModel previewAnchorModel2 = previewTagModel5.anchorModel;
        }
    }

    private final void a(View view, Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        function12.invoke((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        view.requestLayout();
    }

    private final GradientDrawable b(float f2, int i2) {
        if (f2 < 0 || i2 < 0) {
            return null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f2);
        gradientDrawable.setColor(i2);
        return gradientDrawable;
    }

    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$loadWebpImage$controllerListener$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onFinalImageSet", "", "id", "", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class r extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
        r() {
        }

        @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                if (ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                    com.facebook.fresco.animation.b.a aVar = (com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class) ? null : animatable2, com.facebook.fresco.animation.b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (aVar != null) {
                        aVar.a((com.facebook.fresco.animation.a.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.drawsomething.g(((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(), CongestionController.MAX_REQUEST_FREQUENCY_REALTIME), com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        this.I.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(str).c(true), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new r(), com.facebook.drawee.b.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o(), com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        if (System.currentTimeMillis() - this.U < this.V) {
            return;
        }
        this.U = System.currentTimeMillis();
        j();
    }

    private final void h() {
        SpliceLabel spliceLabel;
        try {
            LabelInfo labelInfo = this.l;
            if (labelInfo != null && (spliceLabel = labelInfo.spliceabel) != null) {
                this.v.setText((CharSequence) ZeusTransformUtils.preCheckCast(spliceLabel.text, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                this.v.setTextColor(Color.parseColor(spliceLabel.text_color));
                if (spliceLabel.icon_image != null) {
                    this.x.setVisibility(0);
                    com.bytedance.android.live.core.utils.x.a(spliceLabel.icon_image).a(true).a(this.x);
                } else {
                    this.x.setVisibility(8);
                }
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(spliceLabel.background_color, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(Color.parseColor(spliceLabel.background_color));
                    gradientDrawable.setCornerRadius(an.a(3.0f));
                    this.w.setBackground((Drawable) ZeusTransformUtils.preCheckCast(gradientDrawable, Drawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                } else if (spliceLabel.background_image != null) {
                    com.bytedance.android.live.core.utils.x.a(spliceLabel.background_image).a(this.w);
                } else {
                    this.y.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.bg_btn_live_icon_tag, "drawable", "bg_btn_live_icon_tag"));
                }
            }
            LabelInfo labelInfo2 = this.l;
            if ((labelInfo2 != null ? labelInfo2.spliceabel : null) == null) {
                this.x.setVisibility(8);
                this.y.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.bg_btn_live_icon_tag, "drawable", "bg_btn_live_icon_tag"));
            }
            PreviewTagModel previewTagModel = this.k;
            if (previewTagModel == null || !previewTagModel.liveLabelIsMediumWeight) {
                return;
            }
            this.v.setTypeface(Typeface.defaultFromStyle(1));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        PreviewAnchorModel previewAnchorModel;
        Room room = this.O;
        if (room != null) {
            this.R.a(room, this.a);
            this.S.a(room, this.a);
            if (this.ak == null) {
                b(room);
            }
            this.s.setVisibility(0);
            User owner = room.getOwner();
            kotlin.jvm.internal.l.b(owner, "it.owner");
            if (owner.getAvatarThumb() != null && this.ak == null && this.ay) {
                this.H.setVisibility(0);
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(this.H, ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                User owner2 = room.getOwner();
                kotlin.jvm.internal.l.b(owner2, "it.owner");
                com.bytedance.android.livesdk.chatroom.n.x.a(imageView, owner2.getAvatarThumb(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
            } else {
                this.H.setVisibility(8);
            }
            if (this.ak == null) {
                if (this.ay) {
                    TextView textView = this.q;
                    User owner3 = room.getOwner();
                    kotlin.jvm.internal.l.b(owner3, "it.owner");
                    textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(owner3.getRealNickName(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                } else {
                    TextView textView2 = this.q;
                    StringBuilder sb = new StringBuilder();
                    sb.append('@');
                    User owner4 = room.getOwner();
                    kotlin.jvm.internal.l.b(owner4, "it.owner");
                    sb.append(owner4.getRealNickName());
                    textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(sb.toString(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                this.q.setVisibility(0);
            } else {
                this.q.setVisibility(8);
            }
            PreviewTagModel previewTagModel = this.k;
            if (previewTagModel != null && (previewAnchorModel = previewTagModel.anchorModel) != null) {
                this.q.setTextSize(previewAnchorModel.nameLabelFont);
                a((View) ZeusTransformUtils.preCheckCast(this.u, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new d(previewAnchorModel, this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            bx.a(this, (Function1) ZeusTransformUtils.preCheckCast(new e(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            setOnLongClickListener((View.OnLongClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnLongClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            ImageModel cover = room.getCover();
            if (this.a) {
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(room.videoFeedTag, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!(charSequence == null || charSequence.length() == 0)) {
                    kotlin.jvm.internal.l.a(room.videoFeedTag, ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_living, "string", "ttlive_living")));
                }
                this.z.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_click_enter_live_room, "string", "ttlive_click_enter_live_room")), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                this.C.setVisibility(0);
                this.u.setVisibility(0);
            } else {
                this.u.setVisibility(8);
                this.z.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_finished, "string", "ttlive_live_finished")), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                LivePlayerView livePlayerView = this.o;
                if (livePlayerView != null) {
                    livePlayerView.setVisibility(8);
                }
                this.C.setVisibility(8);
            }
            this.p.post((Runnable) ZeusTransformUtils.preCheckCast(new g(room.background, cover, this), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            a(0, 0, 0, 0);
            j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$bindData$1$3"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements View.OnLongClickListener {
        f() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (StandalonePreviewCoverView.this.getO() == null) {
                return false;
            }
            StandalonePreviewCoverView.this.w();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$bindData$1$4"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g implements Runnable {
        final /* synthetic */ ImageModel a;
        final /* synthetic */ ImageModel b;
        final /* synthetic */ StandalonePreviewCoverView c;

        g(ImageModel imageModel, ImageModel imageModel2, StandalonePreviewCoverView standalonePreviewCoverView) {
            this.a = imageModel;
            this.b = imageModel2;
            this.c = standalonePreviewCoverView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.c.S.getF()) {
                return;
            }
            if (this.a != null) {
                ImageModel imageModel = new ImageModel();
                imageModel.mUrls = this.a.getUrls();
                imageModel.mUri = this.a.getUri();
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.c.p, imageModel, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(5, 0.0f, null), com.facebook.imagepipeline.k.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            float b = an.b() / an.a();
            if (this.b != null) {
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.c.p, this.b, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(2, b, null), com.facebook.imagepipeline.k.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("res://");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(context, "context");
            sb.append(context.getPackageName());
            sb.append("/");
            sb.append(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_default_bg, "drawable", "ttlive_ic_live_default_bg"));
            com.bytedance.android.livesdk.chatroom.utils.l.a(this.c.p, sb.toString(), (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(5, b, null), com.facebook.imagepipeline.k.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final void j() {
        com.bytedance.android.livesdk.al.e k2;
        Room room = this.O;
        if (room == null || (k2 = com.bytedance.android.livesdk.al.h.k()) == null) {
            return;
        }
        k2.a(room.getId(), "preview_status_check", (ICheckRoomStatusCallback) ZeusTransformUtils.preCheckCast(new i(), ICheckRoomStatusCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$checkLiveAlive$1$1", "Lcom/bytedance/android/livesdkapi/service/ICheckRoomStatusCallback;", "onFailed", "", "onSuccess", "alive", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i implements ICheckRoomStatusCallback {
        @Override // com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback
        public void onFailed() {
        }

        i() {
        }

        @Override // com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback
        public void onSuccess(boolean z) {
            if (z != StandalonePreviewCoverView.this.a) {
                StandalonePreviewCoverView.this.a = z;
                if (StandalonePreviewCoverView.this.ac && !z) {
                    StandalonePreviewCoverView.this.ac = false;
                }
                StandalonePreviewCoverView.this.i();
            }
            ILiveStatusListenerWrapper iLiveStatusListenerWrapper = StandalonePreviewCoverView.this.aJ;
            if (iLiveStatusListenerWrapper != null) {
                iLiveStatusListenerWrapper.onLiveStatusChange(z);
            }
            if (z) {
                return;
            }
            StandalonePreviewCoverView.this.m();
            StandalonePreviewCoverView.this.r();
            LivePlayerView livePlayerView = StandalonePreviewCoverView.this.o;
            if (livePlayerView != null) {
                livePlayerView.release();
            }
            LivePlayerView livePlayerView2 = StandalonePreviewCoverView.this.o;
            if (livePlayerView2 != null) {
                livePlayerView2.setVisibility(8);
            }
            Room o = StandalonePreviewCoverView.this.getO();
            if (o != null) {
                com.bytedance.android.live.base.b_.a aVar = new com.bytedance.android.live.base.b_.a();
                aVar.b = o.getOwnerUserId();
                aVar.a = o.getId();
                aVar.c = true;
                StandalonePreviewCoverView.this.W = true;
            }
        }
    }

    private final void b(Room room) {
        String title;
        PreviewAnchorModel previewAnchorModel;
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room.getTitle(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            title = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_title_default, "string", "ttlive_live_title_default"));
        } else {
            title = room.getTitle();
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room.contentTag, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            this.r.setText((CharSequence) ZeusTransformUtils.preCheckCast(title + " #" + room.contentTag, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            this.r.setText((CharSequence) ZeusTransformUtils.preCheckCast(title, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        PreviewTagModel previewTagModel = this.k;
        if (previewTagModel != null && (previewAnchorModel = previewTagModel.anchorModel) != null) {
            try {
                this.r.setTextSize(previewAnchorModel.titleFont);
                this.r.setTextColor(Color.parseColor(previewAnchorModel.titleColor));
                a((View) ZeusTransformUtils.preCheckCast(this.r, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new h(previewAnchorModel, this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                if (previewAnchorModel.titleSingleLine) {
                    this.r.setMaxLines(1);
                }
            } catch (Exception e2) {
                Logger.e(e2.getMessage());
            }
        }
        this.r.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, int i3) {
        if (!this.T && i2 > 0 && i3 > 0) {
            LivePlayerView livePlayerView = this.o;
            if (livePlayerView == null) {
                kotlin.jvm.internal.l.a();
            }
            ViewGroup.LayoutParams layoutParams = livePlayerView.getLayoutParams();
            if (layoutParams == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            float screenWidth = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) / UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (i2 > i3) {
                marginLayoutParams.width = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                marginLayoutParams.height = (int) (marginLayoutParams.width * (i3 / i2));
                marginLayoutParams.topMargin = ay.b(124.0f) + this.aB;
                LivePlayerView livePlayerView2 = this.o;
                if (livePlayerView2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                livePlayerView2.getRenderView().setScaleType(0);
            } else if (screenWidth >= 0.6666667f) {
                marginLayoutParams.height = UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                marginLayoutParams.width = (int) ((marginLayoutParams.height * i2) / i3);
                marginLayoutParams.topMargin = 0;
                LivePlayerView livePlayerView3 = this.o;
                if (livePlayerView3 == null) {
                    kotlin.jvm.internal.l.a();
                }
                livePlayerView3.setScaleType(2);
            } else {
                marginLayoutParams.width = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                marginLayoutParams.height = -1;
                marginLayoutParams.topMargin = 0;
                LivePlayerView livePlayerView4 = this.o;
                if (livePlayerView4 == null) {
                    kotlin.jvm.internal.l.a();
                }
                livePlayerView4.setScaleType(2);
            }
            LivePlayerView livePlayerView5 = this.o;
            if (livePlayerView5 == null) {
                kotlin.jvm.internal.l.a();
            }
            livePlayerView5.getRenderView().setVideoSize(i2, i3);
            LivePlayerView livePlayerView6 = this.o;
            if (livePlayerView6 == null) {
                kotlin.jvm.internal.l.a();
            }
            View selfView = livePlayerView6.getRenderView().getSelfView();
            if (selfView != null) {
                selfView.setTranslationX(0.0f);
            }
            LivePlayerView livePlayerView7 = this.o;
            if (livePlayerView7 == null) {
                kotlin.jvm.internal.l.a();
            }
            ViewGroup.LayoutParams layoutParams2 = livePlayerView7.getRenderView().getLayoutParams();
            if (layoutParams2 == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, FrameLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).gravity = 17;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(marginLayoutParams, FrameLayout.LayoutParams.class) ? null : marginLayoutParams, FrameLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (layoutParams3 != null) {
                layoutParams3.gravity = 1;
            }
            LivePlayerView livePlayerView8 = this.o;
            if (livePlayerView8 == null) {
                kotlin.jvm.internal.l.a();
            }
            livePlayerView8.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public void a(int i2, int[] iArr) {
        if (iArr != null) {
            if (!(iArr.length >= 3)) {
                iArr = null;
            }
            if (iArr != null) {
                a(i2, iArr[0], iArr[1], iArr[2]);
            }
        }
    }

    private final void a(int i2, int i3, int i4, int i5) {
        LivePlayerView livePlayerView = this.o;
        ViewGroup.LayoutParams layoutParams = livePlayerView != null ? livePlayerView.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class) ? layoutParams : null, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i2 == 0) {
            this.T = false;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = 0;
            }
        } else if (i2 == 1) {
            this.T = true;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = this.ab < this.aa ? ay.b(124.0f) + this.aB : 0;
            }
        } else if (i2 == 2) {
            this.T = true;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = this.ab < this.aa ? ay.b(124.0f) + this.aB : 0;
            }
        }
        if (i2 > 0) {
            q();
        }
        LivePlayerView livePlayerView2 = this.o;
        if (livePlayerView2 != null) {
            livePlayerView2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public final void a(Room room) {
        Room room2;
        Room room3;
        kotlin.jvm.internal.l.d(room, "room");
        this.O = room;
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.aD, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            Room room4 = this.O;
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room4 != null ? room4.adRawString : null, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && (room3 = this.O) != null) {
                room3.adRawString = this.aD;
            }
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.aj, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && (room2 = this.O) != null) {
            room2.setRequestId(this.aj);
        }
        this.Q = new com.bytedance.android.live.liveinteract.api.c_.f((a.a) ZeusTransformUtils.preCheckCast(this, a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ILivePlayerClient iLivePlayerClient = this.N;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.release();
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(context, "context");
        ILivePlayerScene preview = LivePlayerScene.INSTANCE.getPREVIEW();
        String valueOf = String.valueOf(getRoomId());
        boolean z2 = this.d;
        LivePlayerView livePlayerView = new LivePlayerView(context, new LivePlayerConfig(preview, valueOf, null, z2, null, false, false, z2 ? IRenderView.RenderViewType.KEEP_TEXTURE_RENDER_VIEW : IRenderView.RenderViewType.TEXTURE_VIEW, false, 0, false, 1908, null));
        this.o = livePlayerView;
        if (livePlayerView == null) {
            kotlin.jvm.internal.l.a();
        }
        this.N = livePlayerView.getClient();
        this.n.removeAllViews();
        this.n.addView((View) ZeusTransformUtils.preCheckCast(this.o, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.l = room.dynamicLabel;
        i();
        h();
        j();
        Room room5 = this.O;
        if (room5 != null) {
            if (!this.a) {
                return;
            }
            LiveRequest.Builder builder = new LiveRequest.Builder();
            LiveMode streamType = room5.getStreamType();
            kotlin.jvm.internal.l.b(streamType, "it.streamType");
            LiveRequest build = builder.streamType(streamType).preview(true).mute(true).build();
            build.setLegacyPullUrl(room5.buildPullUrl());
            build.setLegacySdkParams(room5.getSdkParams());
            LivePlayerView livePlayerView2 = this.o;
            if (livePlayerView2 == null) {
                kotlin.jvm.internal.l.a();
            }
            livePlayerView2.getClient().stream(build, (Function1) ZeusTransformUtils.preCheckCast(new ae(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            LivePlayerView livePlayerView3 = this.o;
            if (livePlayerView3 == null) {
                kotlin.jvm.internal.l.a();
            }
            livePlayerView3.setScaleType(2);
            a(0, 0, 0, 0);
        }
        this.R.b();
    }

    private final void a(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LivePlayerView livePlayerView = this.o;
        if (livePlayerView == null) {
            kotlin.jvm.internal.l.a();
        }
        IRoomEventHub eventHub = livePlayerView.getClient().getEventHub();
        eventHub.getVideoSizeChanged().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new u(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getSeiUpdate().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new v(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getPlaying().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new w(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getPlayPrepared().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new x(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getPlayComplete().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new y(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getFirstFrame().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new z(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getPlayerMediaError().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new aa(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void b() {
        if (this.e && this.f > 0 && this.az) {
            if (System.currentTimeMillis() - this.f < 3000) {
                com.bytedance.android.livesdk.preview.c.a().b(getRoomId());
            }
            this.f = 0L;
        }
        this.e = false;
        this.aA = false;
        if (this.O == null) {
            this.aF = true;
            return;
        }
        this.aF = false;
        this.ad = true;
        this.s.setVisibility(0);
        this.s.setAlpha(1.0f);
        LivePlayerView livePlayerView = this.o;
        if (livePlayerView != null) {
            livePlayerView.setVisibility(0);
        }
        this.T = false;
        this.C.resumeAnimation();
        this.b = System.currentTimeMillis();
        o();
        m();
        if (this.a) {
            s();
            if (this.az) {
                com.bytedance.android.livesdk.preview.c.a().a((c.a) ZeusTransformUtils.preCheckCast(this, c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        k();
    }

    private final void k() {
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(Observable.intervalRange(0L, 0L, 5L, 0L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnComplete((Action) ZeusTransformUtils.preCheckCast(new b(), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((View) ZeusTransformUtils.preCheckCast(this, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ObservableConverter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.bytedance.android.live.core.rxutils.autodispose.y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements Action {
        b() {
        }

        public final void run() {
            if (Build.VERSION.SDK_INT >= 21) {
                StandalonePreviewCoverView.this.l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        RoomGuideModel roomGuideModel;
        PreviewTagModel previewTagModel = this.k;
        if (previewTagModel == null || (roomGuideModel = previewTagModel.roomGuideModel) == null) {
            return;
        }
        Drawable background = this.M.getBackground();
        if (background == null) {
            throw new kotlin.u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 0.15f);
        ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new af(gradientDrawable, this), ValueAnimator.AnimatorUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kotlin.jvm.internal.l.b(ofFloat, "valueAnimator");
        ofFloat.setDuration(300L);
        ofFloat.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.2f, 0.3f);
        ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new ag(roomGuideModel, gradientDrawable, this), ValueAnimator.AnimatorUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(ah.a, ValueAnimator.AnimatorUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kotlin.jvm.internal.l.b(ofFloat2, "strokeAnimator");
        ofFloat2.setDuration(300L);
        ofFloat2.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$updateAGBWithAnim$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$af */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class af implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ GradientDrawable a;
        final /* synthetic */ StandalonePreviewCoverView b;

        af(GradientDrawable gradientDrawable, StandalonePreviewCoverView standalonePreviewCoverView) {
            this.a = gradientDrawable;
            this.b = standalonePreviewCoverView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            GradientDrawable gradientDrawable = this.a;
            StandalonePreviewCoverView standalonePreviewCoverView = this.b;
            kotlin.jvm.internal.l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new kotlin.u("null cannot be cast to non-null type kotlin.Float");
            }
            gradientDrawable.setColor(standalonePreviewCoverView.a(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue(), -1));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$updateAGBWithAnim$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$ag */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ag implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ RoomGuideModel a;
        final /* synthetic */ GradientDrawable b;
        final /* synthetic */ StandalonePreviewCoverView c;

        ag(RoomGuideModel roomGuideModel, GradientDrawable gradientDrawable, StandalonePreviewCoverView standalonePreviewCoverView) {
            this.a = roomGuideModel;
            this.b = gradientDrawable;
            this.c = standalonePreviewCoverView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            GradientDrawable gradientDrawable = this.b;
            int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.borderWidth);
            StandalonePreviewCoverView standalonePreviewCoverView = this.c;
            kotlin.jvm.internal.l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue != null) {
                gradientDrawable.setStroke(dip2Px, standalonePreviewCoverView.a(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue(), -1));
                return;
            }
            throw new kotlin.u("null cannot be cast to non-null type kotlin.Float");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        PreviewEndModel previewEndModel;
        Animatable r2;
        if (this.a) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.D, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 8);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.M, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.K, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 8);
            UIUtils.setViewVisibility(this.L, 8);
            this.J.setText(ZeusTransformUtils.mapRes(R.string.ttlive_click_enter_live_room, "string", "ttlive_click_enter_live_room"));
            b(this.aE);
            return;
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.M, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 8);
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.D, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
        com.facebook.drawee.g.a controller = this.I.getController();
        if (controller != null && (r2 = controller.r()) != null) {
            r2.stop();
        }
        PreviewTagModel previewTagModel = this.k;
        if (previewTagModel == null || (previewEndModel = previewTagModel.endModel) == null) {
            return;
        }
        this.z.setTextSize(previewEndModel.font);
        a((View) ZeusTransformUtils.preCheckCast(this.z, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new ab(previewEndModel, this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void release() {
        Animatable r2;
        LivePlayerView livePlayerView;
        this.aA = false;
        this.aG = false;
        this.aF = false;
        r();
        this.ad = false;
        if (this.O != null) {
            if (!this.e && (livePlayerView = this.o) != null) {
                livePlayerView.release();
            }
            Disposable disposable = this.aI;
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
            n();
            this.R.a();
            this.C.pauseAnimation();
            com.facebook.drawee.g.a controller = this.I.getController();
            if (controller != null && (r2 = controller.r()) != null) {
                r2.stop();
            }
            AnimatorSet animatorSet = this.aO;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (this.e || this.f > 0) {
                return;
            }
            m();
        }
    }

    public void setMute(boolean isMute) {
        ILivePlayerClient client;
        ILivePlayerClient client2;
        this.aK = isMute;
        if (isMute) {
            LivePlayerView livePlayerView = this.o;
            if (livePlayerView == null || (client2 = livePlayerView.getClient()) == null) {
                return;
            }
            client2.mute();
            return;
        }
        LivePlayerView livePlayerView2 = this.o;
        if (livePlayerView2 == null || (client = livePlayerView2.getClient()) == null) {
            return;
        }
        client.unmute();
    }

    public void setLiveStatusListener(ILiveStatusListenerWrapper listener) {
        this.aJ = (ILiveStatusListenerWrapper) ZeusTransformUtils.wrapperContextForParams(listener, ILiveStatusListenerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(boolean z2) {
        if (z2 && this.K.getVisibility() == 0 && this.az) {
            com.bytedance.android.livesdk.preview.c.a().b(getRoomId());
        }
        m();
        r();
    }

    public final void setCustomBottomView(View view) {
        kotlin.jvm.internal.l.d(view, "view");
        this.ak = view;
        this.H.setVisibility(8);
        this.r.setVisibility(8);
        this.q.setVisibility(8);
        this.F.addView(view);
    }

    public final void setOnDislikeCallback(EmptyCallbackWrapper callback) {
        this.ag = (Function0) ZeusTransformUtils.preCheckCast(new ac((EmptyCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(callback, EmptyCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final Bundle getExtra() {
        Bundle bundle = this.ae;
        if (bundle != null) {
            if (bundle == null) {
                kotlin.jvm.internal.l.a();
            }
            return bundle;
        }
        Bundle bundle2 = new Bundle();
        Room room = this.O;
        if (room != null) {
            if (room == null) {
                kotlin.jvm.internal.l.a();
            }
            bundle2.putLong(ILiveRoomPlayFragment.EXTRA_ROOM_ID, room.getRoomId());
        }
        return bundle2;
    }

    public final void setExtra(Bundle bundle) {
        kotlin.jvm.internal.l.d(bundle, "bundle");
        this.ae = bundle;
    }

    public final void setDynamicLabel(LabelInfo label) {
        this.af = label;
    }

    private final void n() {
        if (this.b > 0 && this.O != null) {
            Map<String, String> commonLogMap = getCommonLogMap();
            commonLogMap.put(Api.KEY_DURATION, String.valueOf(getDurationTime()));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_window_duration_v2", commonLogMap, LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
            this.b = 0L;
        }
    }

    private final void o() {
        Room room = this.O;
        if (room != null) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_show", getCommonLogMap(), LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
            LiveAdHelper.a(LiveAdHelper.a, room, null, 2, null);
        }
    }

    private final long getDurationTime() {
        long currentTimeMillis = System.currentTimeMillis() - this.b;
        if (currentTimeMillis < 0) {
            return 0L;
        }
        return currentTimeMillis;
    }

    public boolean isVersionSupported(int ver) {
        b(ver);
        return ay.a(Integer.valueOf(ver), new Object[]{1, 3, 5});
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00bd, code lost:
    
        if (r1 != true) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData r17) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.preview.StandalonePreviewCoverView.onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData):void");
    }

    private final int[] a(int i2, int i3, int i4, int i5, SeiRegion seiRegion) {
        int[] iArr = new int[2];
        float f2 = i2 / i4;
        float f3 = i5;
        float f4 = i3 / f3;
        if (f2 <= f4) {
            f2 = f4;
        }
        seiRegion.getX();
        seiRegion.getWidth();
        double d2 = f3 * f2;
        int y2 = (int) (((1 - seiRegion.getY()) - seiRegion.getHeight()) * d2);
        seiRegion.getWidth();
        int height = (int) ((d2 * seiRegion.getHeight()) + 0.5d);
        iArr[0] = y2;
        iArr[1] = height;
        return iArr;
    }

    public void a(String[] strArr, boolean[] zArr) {
        this.S.a(strArr, zArr);
        this.R.a(strArr, zArr);
    }

    public void b(int i2) {
        this.S.a(i2);
        this.R.a(i2);
    }

    public void c() {
        this.R.c();
        this.S.d();
    }

    private final void b(boolean z2) {
        IRenderView renderView;
        IRenderView renderView2;
        LivePlayerView livePlayerView = this.o;
        ViewGroup.LayoutParams layoutParams = (livePlayerView == null || (renderView2 = livePlayerView.getRenderView()) == null) ? null : renderView2.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class) ? layoutParams : null, FrameLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (layoutParams2 != null) {
            layoutParams2.gravity = z2 ? 85 : 17;
            LivePlayerView livePlayerView2 = this.o;
            if (livePlayerView2 == null || (renderView = livePlayerView2.getRenderView()) == null) {
                return;
            }
            renderView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(boolean z2) {
        ILivePlayerClient client;
        Room room = this.O;
        if (room != null) {
            if (this.aA && !z2) {
                d(false);
            }
            r();
            Bundle bundle = new Bundle();
            LivePlayerView livePlayerView = this.o;
            if (livePlayerView != null && (client = livePlayerView.getClient()) != null) {
                if (this.d) {
                    client.setShouldDestroy(false);
                    bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_SHARE_URL, room.getMultiStreamData());
                    bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_ENTER_PREVIEW_SMOOTH, true);
                } else {
                    LivePlayerView livePlayerView2 = this.o;
                    if (livePlayerView2 != null) {
                        livePlayerView2.release();
                    }
                }
                if (this.az) {
                    bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_LIVE_IS_AUTO_ENTER_ROOM, z2);
                }
                bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_STREAM_URL, room.buildPullUrl());
                bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_SDK_PARAMS, room.getSdkParams());
                bundle.putString("anchor_id", room.getOwnerUserId());
                Bundle bundle2 = new Bundle();
                bundle2.putString("enter_from_merge", this.i);
                bundle2.putString("enter_method", this.j);
                bundle2.putString("anchor_id", room.getOwnerUserId());
                bundle2.putString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, room.getRequestId());
                if (this.aC) {
                    bundle.putInt(ILiveRoomPlayFragment.DESIRED_TOP_SPACE_HEIGHT, 0);
                    bundle.putInt(ILiveRoomPlayFragment.EXTRA_INTERACTION_LAYER_MARGIN_TOP, this.aB);
                    bundle2.putInt(ILiveRoomPlayFragment.EXTRA_INTERACTION_LAYER_MARGIN_TOP, this.aB);
                }
                bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
                bundle.putInt(ILiveRoomPlayFragment.EXTRA_STREAM_TYPE, room.getStreamType().ordinal());
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.aD, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                room.adRawString = this.aD;
            }
            LiveAdHelper.a.a(bundle, room);
            String string = this.aP.getString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB);
            if (string != null) {
                bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB, string);
            }
            TTLiveSDK.hostService().action().startLive((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), room.getId(), bundle);
            if (this.d) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!ZeusTransformUtils.instanceOf(context, Activity.class)) {
                    context = null;
                }
                Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (activity != null) {
                    activity.overridePendingTransition(0, 0);
                }
            }
            this.e = true;
            LiveAdHelper.b(LiveAdHelper.a, room, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        if (this.az) {
            com.bytedance.android.livesdk.preview.c.a().c(getRoomId());
        }
    }

    @Override // com.bytedance.android.livesdk.preview.c.a
    public long getRoomId() {
        Room room = this.O;
        if (room != null) {
            return room.getRoomId();
        }
        return -1L;
    }

    @Override // com.bytedance.android.livesdk.preview.c.a
    public View getView() {
        return (View) ZeusTransformUtils.preCheckCast(this, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void stream() {
        if (!this.P) {
            ILiveStatusListenerWrapper iLiveStatusListenerWrapper = this.aJ;
            if (iLiveStatusListenerWrapper != null) {
                iLiveStatusListenerWrapper.onRoomInvalid();
                return;
            }
            return;
        }
        Room room = this.O;
        if (room != null) {
            this.aG = false;
            try {
                a(room);
            } catch (Exception unused) {
            }
        } else if (room == null) {
            this.aG = true;
            if (this.aH) {
                return;
            }
            String str = this.ai;
            if (str != null) {
                if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) {
                    d();
                    return;
                }
            }
            String str2 = this.ai;
            if (str2 != null) {
                a(str2);
            }
        }
    }

    public void show() {
        if (this.O != null) {
            this.aF = false;
            b();
        } else {
            this.aF = true;
        }
    }

    @Override // com.bytedance.android.livesdk.preview.c.a
    public void a(int i2) {
        if (i2 > 0) {
            if (!this.aN) {
                u();
                this.aN = true;
                c(i2);
                return;
            }
            this.M.setAlpha(1.0f);
            this.J.setText((CharSequence) ZeusTransformUtils.preCheckCast("" + i2 + "秒后进入直播间", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return;
        }
        if (i2 == 0 && this.a) {
            c(true);
            v();
            this.f = System.currentTimeMillis();
        }
    }

    private final void c(int i2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.M, (Property<RelativeLayout, Float>) View.ALPHA, 1.0f, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.M, (Property<RelativeLayout, Float>) View.ALPHA, 0.0f, 1.0f);
        kotlin.jvm.internal.l.b(ofFloat, "animator1");
        ofFloat.setDuration(150L);
        kotlin.jvm.internal.l.b(ofFloat2, "animator2");
        ofFloat2.setDuration(150L);
        ofFloat.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new a(i2), Animator.AnimatorListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        AnimatorSet animatorSet = new AnimatorSet();
        this.aO = animatorSet;
        if (animatorSet != null) {
            animatorSet.playSequentially((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        AnimatorSet animatorSet2 = this.aO;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
    }

    /* compiled from: StandalonePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$animateTips$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ int b;

        /* compiled from: StandalonePreviewCoverView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/StandalonePreviewCoverView$animateTips$1$onAnimationEnd$1$1"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.livesdk.preview.i$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        static final class C0005a extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
            final /* synthetic */ RoomGuideModel a;
            final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0005a(RoomGuideModel roomGuideModel, a aVar) {
                super(1);
                this.a = roomGuideModel;
                this.b = aVar;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return kotlin.ab.a;
            }

            public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
                kotlin.jvm.internal.l.d(marginLayoutParams, "it");
                marginLayoutParams.leftMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(StandalonePreviewCoverView.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.separatorMargin);
                marginLayoutParams.rightMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(StandalonePreviewCoverView.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.separatorMargin);
            }
        }

        a(int i) {
            this.b = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            RoomGuideModel roomGuideModel;
            StandalonePreviewCoverView standalonePreviewCoverView = StandalonePreviewCoverView.this;
            standalonePreviewCoverView.b(standalonePreviewCoverView.aE);
            StandalonePreviewCoverView.this.J.setText((CharSequence) ZeusTransformUtils.preCheckCast("" + this.b + "秒后进入直播间", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            UIUtils.setViewVisibility(StandalonePreviewCoverView.this.L, 0);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(StandalonePreviewCoverView.this.K, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
            StandalonePreviewCoverView.this.aA = true;
            PreviewTagModel previewTagModel = StandalonePreviewCoverView.this.k;
            if (previewTagModel == null || (roomGuideModel = previewTagModel.roomGuideModel) == null) {
                return;
            }
            StandalonePreviewCoverView standalonePreviewCoverView2 = StandalonePreviewCoverView.this;
            StandalonePreviewCoverView.a(standalonePreviewCoverView2, standalonePreviewCoverView2.L, (Function1) ZeusTransformUtils.preCheckCast(new C0005a(roomGuideModel, this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final Map<String, String> getCommonLogMap() {
        Room room = this.O;
        if (room != null) {
            kotlin.n[] nVarArr = new kotlin.n[7];
            nVarArr[0] = kotlin.t.a("enter_from_merge", this.i);
            nVarArr[1] = kotlin.t.a("enter_method", this.j);
            nVarArr[2] = kotlin.t.a("anchor_id", room.getOwnerUserId());
            nVarArr[3] = kotlin.t.a(IPerformanceManager.Params.room_id, room.getIdStr());
            nVarArr[4] = kotlin.t.a(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, room.getRequestId());
            nVarArr[5] = kotlin.t.a(IPerformanceManager.Params.room_type, room.isMediaRoom() ? "media" : "normal");
            nVarArr[6] = kotlin.t.a("action_type", "click");
            Map<String, String> b2 = ak.b(nVarArr);
            String string = this.aP.getString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB);
            if (string == null) {
                string = "";
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                b2.put("enter_from_tob", string);
            }
            LiveAdHelper.a.a(b2, room);
            return b2;
        }
        return (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final void s() {
        if (this.O != null) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_play_guide_show", getCommonLogMap(), LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        if (this.O != null) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_play_guide_click", getCommonLogMap(), LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
        }
    }

    private final void u() {
        if (this.O != null) {
            Map<String, String> commonLogMap = getCommonLogMap();
            commonLogMap.put("cancel_button", "1");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_play_countdown_show", commonLogMap, LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(boolean z2) {
        if (this.O != null) {
            Map<String, String> commonLogMap = getCommonLogMap();
            commonLogMap.put("cancel_button", "1");
            commonLogMap.put("area", z2 ? "cancel" : "other");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_play_countdown_click", commonLogMap, LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
        }
    }

    private final void v() {
        if (this.O != null) {
            Map<String, String> commonLogMap = getCommonLogMap();
            commonLogMap.put("cancel_button", "1");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_countdown_autoplay", commonLogMap, LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        m();
        r();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(context, Activity.class)) {
            context = null;
        }
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity != null) {
            new com.bytedance.android.livesdk.dislike.b(activity, (Function0) ZeusTransformUtils.preCheckCast(new ad(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        Room room = this.O;
        if (room != null) {
            c(room);
            ((DislikeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(DislikeApi.class), DislikeApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).dislikeRoomForDouyin(room.getId(), room.getOwner().getId(), room.getRequestId(), "", this.i, this.j, "", "", "", "", 1).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(t.a, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new s(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final void c(Room room) {
        Map<String, String> commonLogMap = getCommonLogMap();
        String log_pb = room.getLog_pb();
        if (log_pb == null) {
            log_pb = "";
        }
        commonLogMap.put(ILiveRoomPlayFragment.EXTRA_ENTER_LOG_PB, log_pb);
        commonLogMap.put("room_in_or_out", "out");
        commonLogMap.put("is_ad", "no_ad");
        if ((room != null ? room.extra : null) != null && room.extra.xiguaUid != 0) {
            commonLogMap.put(ILiveRoomPlayFragment.EXTRA_XIGUA_UID, String.valueOf(room.extra.xiguaUid));
        }
        if (room == null || room.appId != 0) {
            commonLogMap.put(ILiveRoomPlayFragment.EXTRA_APP_ID, String.valueOf((room != null ? Long.valueOf(room.appId) : null).longValue()));
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_dislike", commonLogMap, new Object[0]);
    }
}
