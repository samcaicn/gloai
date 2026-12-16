package kotlin.ranges;

import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.NoSuchElementException;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.CharProgression;
import kotlin.ranges.IntProgression;
import kotlin.ranges.LongProgression;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: _Ranges.kt */
@Metadata(d1 = {"\u0000t\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\n\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001e\u001a'\u0010\u0000\u001a\u0002H\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\u0002H\u00012\u0006\u0010\u0003\u001a\u0002H\u0001¢\u0006\u0002\u0010\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0005\u001a\u0012\u0010\u0000\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006\u001a\u0012\u0010\u0000\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007\u001a\u0012\u0010\u0000\u001a\u00020\b*\u00020\b2\u0006\u0010\u0003\u001a\u00020\b\u001a\u0012\u0010\u0000\u001a\u00020\t*\u00020\t2\u0006\u0010\u0003\u001a\u00020\t\u001a\u0012\u0010\u0000\u001a\u00020\n*\u00020\n2\u0006\u0010\u0003\u001a\u00020\n\u001a'\u0010\u000b\u001a\u0002H\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\u0002H\u00012\u0006\u0010\f\u001a\u0002H\u0001¢\u0006\u0002\u0010\u0004\u001a\u0012\u0010\u000b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005\u001a\u0012\u0010\u000b\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006\u001a\u0012\u0010\u000b\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007\u001a\u0012\u0010\u000b\u001a\u00020\b*\u00020\b2\u0006\u0010\f\u001a\u00020\b\u001a\u0012\u0010\u000b\u001a\u00020\t*\u00020\t2\u0006\u0010\f\u001a\u00020\t\u001a\u0012\u0010\u000b\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\n\u001a3\u0010\r\u001a\u0002H\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\u0002H\u00012\b\u0010\u0003\u001a\u0004\u0018\u0001H\u00012\b\u0010\f\u001a\u0004\u0018\u0001H\u0001¢\u0006\u0002\u0010\u000e\u001a/\u0010\r\u001a\u0002H\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\u0002H\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001a-\u0010\r\u001a\u0002H\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\u0002H\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0012¢\u0006\u0002\u0010\u0013\u001a\u001a\u0010\r\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005\u001a\u001a\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006\u001a\u001a\u0010\r\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007\u001a\u001a\u0010\r\u001a\u00020\b*\u00020\b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b\u001a\u0018\u0010\r\u001a\u00020\b*\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0012\u001a\u001a\u0010\r\u001a\u00020\t*\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t\u001a\u0018\u0010\r\u001a\u00020\t*\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0012\u001a\u001a\u0010\r\u001a\u00020\n*\u00020\n2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n\u001a\u001c\u0010\u0014\u001a\u00020\u0015*\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0087\n¢\u0006\u0002\u0010\u0019\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u001a\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0002\b\u001b\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u001a\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b\u001b\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u001a\u001a\u00020\bH\u0087\u0002¢\u0006\u0002\b\u001b\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u001a\u001a\u00020\tH\u0087\u0002¢\u0006\u0002\b\u001b\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u001a\u001a\u00020\nH\u0087\u0002¢\u0006\u0002\b\u001b\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0002\b\u001c\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u001a\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b\u001c\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u001a\u001a\u00020\bH\u0087\u0002¢\u0006\u0002\b\u001c\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u001a\u001a\u00020\tH\u0087\u0002¢\u0006\u0002\b\u001c\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u001a\u001a\u00020\nH\u0087\u0002¢\u0006\u0002\b\u001c\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0002\b\u001d\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u001a\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0002\b\u001d\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u001a\u001a\u00020\bH\u0087\u0002¢\u0006\u0002\b\u001d\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u001a\u001a\u00020\tH\u0087\u0002¢\u0006\u0002\b\u001d\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u001a\u001a\u00020\nH\u0087\u0002¢\u0006\u0002\b\u001d\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0002\b\u001e\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u001a\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0002\b\u001e\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u001a\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b\u001e\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u001a\u001a\u00020\tH\u0087\u0002¢\u0006\u0002\b\u001e\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u001a\u001a\u00020\nH\u0087\u0002¢\u0006\u0002\b\u001e\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0002\b\u001f\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\u001a\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0002\b\u001f\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\u001a\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b\u001f\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\u001a\u001a\u00020\bH\u0087\u0002¢\u0006\u0002\b\u001f\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\u001a\u001a\u00020\nH\u0087\u0002¢\u0006\u0002\b\u001f\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0002\b \u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u001a\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0002\b \u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u001a\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b \u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u001a\u001a\u00020\bH\u0087\u0002¢\u0006\u0002\b \u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u001a\u001a\u00020\tH\u0087\u0002¢\u0006\u0002\b \u001a\u0015\u0010\u0014\u001a\u00020\u0015*\u00020!2\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\n\u001a\u001c\u0010\u0014\u001a\u00020\u0015*\u00020!2\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0087\n¢\u0006\u0002\u0010\"\u001a\u0015\u0010\u0014\u001a\u00020\u0015*\u00020!2\u0006\u0010\u001a\u001a\u00020\tH\u0087\n\u001a\u0015\u0010\u0014\u001a\u00020\u0015*\u00020!2\u0006\u0010\u001a\u001a\u00020\nH\u0087\n\u001a\u0015\u0010\u0014\u001a\u00020\u0015*\u00020#2\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\n\u001a\u0015\u0010\u0014\u001a\u00020\u0015*\u00020#2\u0006\u0010\u001a\u001a\u00020\bH\u0087\n\u001a\u001c\u0010\u0014\u001a\u00020\u0015*\u00020#2\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0087\n¢\u0006\u0002\u0010$\u001a\u0015\u0010\u0014\u001a\u00020\u0015*\u00020#2\u0006\u0010\u001a\u001a\u00020\nH\u0087\n\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00050%2\u0006\u0010\u001a\u001a\u00020\bH\u0087\u0002¢\u0006\u0002\b\u001b\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00050%2\u0006\u0010\u001a\u001a\u00020\tH\u0087\u0002¢\u0006\u0002\b\u001b\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00050%2\u0006\u0010\u001a\u001a\u00020\nH\u0087\u0002¢\u0006\u0002\b\u001b\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00060%2\u0006\u0010\u001a\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b\u001c\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\b0%2\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0002\b\u001e\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\b0%2\u0006\u0010\u001a\u001a\u00020\tH\u0087\u0002¢\u0006\u0002\b\u001e\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\b0%2\u0006\u0010\u001a\u001a\u00020\nH\u0087\u0002¢\u0006\u0002\b\u001e\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\t0%2\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0002\b\u001f\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\t0%2\u0006\u0010\u001a\u001a\u00020\bH\u0087\u0002¢\u0006\u0002\b\u001f\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\t0%2\u0006\u0010\u001a\u001a\u00020\nH\u0087\u0002¢\u0006\u0002\b\u001f\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\n0%2\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0002\b \u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\n0%2\u0006\u0010\u001a\u001a\u00020\bH\u0087\u0002¢\u0006\u0002\b \u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\n0%2\u0006\u0010\u001a\u001a\u00020\tH\u0087\u0002¢\u0006\u0002\b \u001a\u0015\u0010&\u001a\u00020'*\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010&\u001a\u00020'*\u00020\u00052\u0006\u0010(\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010&\u001a\u00020)*\u00020\u00052\u0006\u0010(\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010&\u001a\u00020'*\u00020\u00052\u0006\u0010(\u001a\u00020\nH\u0086\u0004\u001a\u0015\u0010&\u001a\u00020**\u00020\u00182\u0006\u0010(\u001a\u00020\u0018H\u0086\u0004\u001a\u0015\u0010&\u001a\u00020'*\u00020\b2\u0006\u0010(\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010&\u001a\u00020'*\u00020\b2\u0006\u0010(\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010&\u001a\u00020)*\u00020\b2\u0006\u0010(\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010&\u001a\u00020'*\u00020\b2\u0006\u0010(\u001a\u00020\nH\u0086\u0004\u001a\u0015\u0010&\u001a\u00020)*\u00020\t2\u0006\u0010(\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010&\u001a\u00020)*\u00020\t2\u0006\u0010(\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010&\u001a\u00020)*\u00020\t2\u0006\u0010(\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010&\u001a\u00020)*\u00020\t2\u0006\u0010(\u001a\u00020\nH\u0086\u0004\u001a\u0015\u0010&\u001a\u00020'*\u00020\n2\u0006\u0010(\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010&\u001a\u00020'*\u00020\n2\u0006\u0010(\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010&\u001a\u00020)*\u00020\n2\u0006\u0010(\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010&\u001a\u00020'*\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0086\u0004\u001a\f\u0010+\u001a\u00020\u0018*\u00020*H\u0007\u001a\f\u0010+\u001a\u00020\b*\u00020'H\u0007\u001a\f\u0010+\u001a\u00020\t*\u00020)H\u0007\u001a\u0013\u0010,\u001a\u0004\u0018\u00010\u0018*\u00020*H\u0007¢\u0006\u0002\u0010-\u001a\u0013\u0010,\u001a\u0004\u0018\u00010\b*\u00020'H\u0007¢\u0006\u0002\u0010.\u001a\u0013\u0010,\u001a\u0004\u0018\u00010\t*\u00020)H\u0007¢\u0006\u0002\u0010/\u001a\f\u00100\u001a\u00020\u0018*\u00020*H\u0007\u001a\f\u00100\u001a\u00020\b*\u00020'H\u0007\u001a\f\u00100\u001a\u00020\t*\u00020)H\u0007\u001a\u0013\u00101\u001a\u0004\u0018\u00010\u0018*\u00020*H\u0007¢\u0006\u0002\u0010-\u001a\u0013\u00101\u001a\u0004\u0018\u00010\b*\u00020'H\u0007¢\u0006\u0002\u0010.\u001a\u0013\u00101\u001a\u0004\u0018\u00010\t*\u00020)H\u0007¢\u0006\u0002\u0010/\u001a\r\u00102\u001a\u00020\u0018*\u00020\u0016H\u0087\b\u001a\u0014\u00102\u001a\u00020\u0018*\u00020\u00162\u0006\u00102\u001a\u000203H\u0007\u001a\r\u00102\u001a\u00020\b*\u00020!H\u0087\b\u001a\u0014\u00102\u001a\u00020\b*\u00020!2\u0006\u00102\u001a\u000203H\u0007\u001a\r\u00102\u001a\u00020\t*\u00020#H\u0087\b\u001a\u0014\u00102\u001a\u00020\t*\u00020#2\u0006\u00102\u001a\u000203H\u0007\u001a\u0014\u00104\u001a\u0004\u0018\u00010\u0018*\u00020\u0016H\u0087\b¢\u0006\u0002\u00105\u001a\u001b\u00104\u001a\u0004\u0018\u00010\u0018*\u00020\u00162\u0006\u00102\u001a\u000203H\u0007¢\u0006\u0002\u00106\u001a\u0014\u00104\u001a\u0004\u0018\u00010\b*\u00020!H\u0087\b¢\u0006\u0002\u00107\u001a\u001b\u00104\u001a\u0004\u0018\u00010\b*\u00020!2\u0006\u00102\u001a\u000203H\u0007¢\u0006\u0002\u00108\u001a\u0014\u00104\u001a\u0004\u0018\u00010\t*\u00020#H\u0087\b¢\u0006\u0002\u00109\u001a\u001b\u00104\u001a\u0004\u0018\u00010\t*\u00020#2\u0006\u00102\u001a\u000203H\u0007¢\u0006\u0002\u0010:\u001a\u0015\u0010;\u001a\u00020!*\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0087\n\u001a\u0015\u0010;\u001a\u00020!*\u00020\u00052\u0006\u0010(\u001a\u00020\bH\u0087\n\u001a\u0015\u0010;\u001a\u00020#*\u00020\u00052\u0006\u0010(\u001a\u00020\tH\u0087\n\u001a\u0015\u0010;\u001a\u00020!*\u00020\u00052\u0006\u0010(\u001a\u00020\nH\u0087\n\u001a\u0015\u0010;\u001a\u00020\u0016*\u00020\u00182\u0006\u0010(\u001a\u00020\u0018H\u0087\n\u001a\u0015\u0010;\u001a\u00020!*\u00020\b2\u0006\u0010(\u001a\u00020\u0005H\u0087\n\u001a\u0015\u0010;\u001a\u00020!*\u00020\b2\u0006\u0010(\u001a\u00020\bH\u0087\n\u001a\u0015\u0010;\u001a\u00020#*\u00020\b2\u0006\u0010(\u001a\u00020\tH\u0087\n\u001a\u0015\u0010;\u001a\u00020!*\u00020\b2\u0006\u0010(\u001a\u00020\nH\u0087\n\u001a\u0015\u0010;\u001a\u00020#*\u00020\t2\u0006\u0010(\u001a\u00020\u0005H\u0087\n\u001a\u0015\u0010;\u001a\u00020#*\u00020\t2\u0006\u0010(\u001a\u00020\bH\u0087\n\u001a\u0015\u0010;\u001a\u00020#*\u00020\t2\u0006\u0010(\u001a\u00020\tH\u0087\n\u001a\u0015\u0010;\u001a\u00020#*\u00020\t2\u0006\u0010(\u001a\u00020\nH\u0087\n\u001a\u0015\u0010;\u001a\u00020!*\u00020\n2\u0006\u0010(\u001a\u00020\u0005H\u0087\n\u001a\u0015\u0010;\u001a\u00020!*\u00020\n2\u0006\u0010(\u001a\u00020\bH\u0087\n\u001a\u0015\u0010;\u001a\u00020#*\u00020\n2\u0006\u0010(\u001a\u00020\tH\u0087\n\u001a\u0015\u0010;\u001a\u00020!*\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0087\n\u001a\n\u0010<\u001a\u00020**\u00020*\u001a\n\u0010<\u001a\u00020'*\u00020'\u001a\n\u0010<\u001a\u00020)*\u00020)\u001a\u0015\u0010=\u001a\u00020**\u00020*2\u0006\u0010=\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010=\u001a\u00020'*\u00020'2\u0006\u0010=\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010=\u001a\u00020)*\u00020)2\u0006\u0010=\u001a\u00020\tH\u0086\u0004\u001a\u0013\u0010>\u001a\u0004\u0018\u00010\u0005*\u00020\u0006H\u0000¢\u0006\u0002\u0010?\u001a\u0013\u0010>\u001a\u0004\u0018\u00010\u0005*\u00020\u0007H\u0000¢\u0006\u0002\u0010@\u001a\u0013\u0010>\u001a\u0004\u0018\u00010\u0005*\u00020\bH\u0000¢\u0006\u0002\u0010A\u001a\u0013\u0010>\u001a\u0004\u0018\u00010\u0005*\u00020\tH\u0000¢\u0006\u0002\u0010B\u001a\u0013\u0010>\u001a\u0004\u0018\u00010\u0005*\u00020\nH\u0000¢\u0006\u0002\u0010C\u001a\u0013\u0010D\u001a\u0004\u0018\u00010\b*\u00020\u0006H\u0000¢\u0006\u0002\u0010E\u001a\u0013\u0010D\u001a\u0004\u0018\u00010\b*\u00020\u0007H\u0000¢\u0006\u0002\u0010F\u001a\u0013\u0010D\u001a\u0004\u0018\u00010\b*\u00020\tH\u0000¢\u0006\u0002\u0010G\u001a\u0013\u0010H\u001a\u0004\u0018\u00010\t*\u00020\u0006H\u0000¢\u0006\u0002\u0010I\u001a\u0013\u0010H\u001a\u0004\u0018\u00010\t*\u00020\u0007H\u0000¢\u0006\u0002\u0010J\u001a\u0013\u0010K\u001a\u0004\u0018\u00010\n*\u00020\u0006H\u0000¢\u0006\u0002\u0010L\u001a\u0013\u0010K\u001a\u0004\u0018\u00010\n*\u00020\u0007H\u0000¢\u0006\u0002\u0010M\u001a\u0013\u0010K\u001a\u0004\u0018\u00010\n*\u00020\bH\u0000¢\u0006\u0002\u0010N\u001a\u0013\u0010K\u001a\u0004\u0018\u00010\n*\u00020\tH\u0000¢\u0006\u0002\u0010O\u001a\u0015\u0010P\u001a\u00020!*\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010P\u001a\u00020!*\u00020\u00052\u0006\u0010(\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010P\u001a\u00020#*\u00020\u00052\u0006\u0010(\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010P\u001a\u00020!*\u00020\u00052\u0006\u0010(\u001a\u00020\nH\u0086\u0004\u001a\u0015\u0010P\u001a\u00020\u0016*\u00020\u00182\u0006\u0010(\u001a\u00020\u0018H\u0086\u0004\u001a\u0015\u0010P\u001a\u00020!*\u00020\b2\u0006\u0010(\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010P\u001a\u00020!*\u00020\b2\u0006\u0010(\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010P\u001a\u00020#*\u00020\b2\u0006\u0010(\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010P\u001a\u00020!*\u00020\b2\u0006\u0010(\u001a\u00020\nH\u0086\u0004\u001a\u0015\u0010P\u001a\u00020#*\u00020\t2\u0006\u0010(\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010P\u001a\u00020#*\u00020\t2\u0006\u0010(\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010P\u001a\u00020#*\u00020\t2\u0006\u0010(\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010P\u001a\u00020#*\u00020\t2\u0006\u0010(\u001a\u00020\nH\u0086\u0004\u001a\u0015\u0010P\u001a\u00020!*\u00020\n2\u0006\u0010(\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010P\u001a\u00020!*\u00020\n2\u0006\u0010(\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010P\u001a\u00020#*\u00020\n2\u0006\u0010(\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010P\u001a\u00020!*\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0086\u0004¨\u0006Q"}, d2 = {"coerceAtLeast", "T", "", "minimumValue", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "", "", "", "", "", "", "coerceAtMost", "maximumValue", "coerceIn", "(Ljava/lang/Comparable;Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "range", "Lkotlin/ranges/ClosedFloatingPointRange;", "(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;", "Lkotlin/ranges/ClosedRange;", "(Ljava/lang/Comparable;Lkotlin/ranges/ClosedRange;)Ljava/lang/Comparable;", "contains", "", "Lkotlin/ranges/CharRange;", "element", "", "(Lkotlin/ranges/CharRange;Ljava/lang/Character;)Z", "value", "byteRangeContains", "doubleRangeContains", "floatRangeContains", "intRangeContains", "longRangeContains", "shortRangeContains", "Lkotlin/ranges/IntRange;", "(Lkotlin/ranges/IntRange;Ljava/lang/Integer;)Z", "Lkotlin/ranges/LongRange;", "(Lkotlin/ranges/LongRange;Ljava/lang/Long;)Z", "Lkotlin/ranges/OpenEndRange;", "downTo", "Lkotlin/ranges/IntProgression;", "to", "Lkotlin/ranges/LongProgression;", "Lkotlin/ranges/CharProgression;", "first", "firstOrNull", "(Lkotlin/ranges/CharProgression;)Ljava/lang/Character;", "(Lkotlin/ranges/IntProgression;)Ljava/lang/Integer;", "(Lkotlin/ranges/LongProgression;)Ljava/lang/Long;", "last", "lastOrNull", "random", "Lkotlin/random/Random;", "randomOrNull", "(Lkotlin/ranges/CharRange;)Ljava/lang/Character;", "(Lkotlin/ranges/CharRange;Lkotlin/random/Random;)Ljava/lang/Character;", "(Lkotlin/ranges/IntRange;)Ljava/lang/Integer;", "(Lkotlin/ranges/IntRange;Lkotlin/random/Random;)Ljava/lang/Integer;", "(Lkotlin/ranges/LongRange;)Ljava/lang/Long;", "(Lkotlin/ranges/LongRange;Lkotlin/random/Random;)Ljava/lang/Long;", "rangeUntil", "reversed", "step", "toByteExactOrNull", "(D)Ljava/lang/Byte;", "(F)Ljava/lang/Byte;", "(I)Ljava/lang/Byte;", "(J)Ljava/lang/Byte;", "(S)Ljava/lang/Byte;", "toIntExactOrNull", "(D)Ljava/lang/Integer;", "(F)Ljava/lang/Integer;", "(J)Ljava/lang/Integer;", "toLongExactOrNull", "(D)Ljava/lang/Long;", "(F)Ljava/lang/Long;", "toShortExactOrNull", "(D)Ljava/lang/Short;", "(F)Ljava/lang/Short;", "(I)Ljava/lang/Short;", "(J)Ljava/lang/Short;", "until", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xi = MediaPlayer.MEDIA_PLAYER_DEFAULT_RENDER, xs = "kotlin/ranges/RangesKt")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class RangesKt___RangesKt extends RangesKt__RangesKt {
    public static final byte coerceAtLeast(byte b, byte b2) {
        return b < b2 ? b2 : b;
    }

    public static final double coerceAtLeast(double d2, double d3) {
        return d2 < d3 ? d3 : d2;
    }

    public static final float coerceAtLeast(float f2, float f3) {
        return f2 < f3 ? f3 : f2;
    }

    public static final int coerceAtLeast(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static final long coerceAtLeast(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static final short coerceAtLeast(short s, short s2) {
        return s < s2 ? s2 : s;
    }

    public static final byte coerceAtMost(byte b, byte b2) {
        return b > b2 ? b2 : b;
    }

    public static final double coerceAtMost(double d2, double d3) {
        return d2 > d3 ? d3 : d2;
    }

    public static final float coerceAtMost(float f2, float f3) {
        return f2 > f3 ? f3 : f2;
    }

    public static final int coerceAtMost(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    public static final long coerceAtMost(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static final short coerceAtMost(short s, short s2) {
        return s > s2 ? s2 : s;
    }

    public static final int first(IntProgression intProgression) {
        l.e(intProgression, "<this>");
        if (intProgression.isEmpty()) {
            throw new NoSuchElementException("Progression " + intProgression + " is empty.");
        }
        return intProgression.getFirst();
    }

    public static final long first(LongProgression longProgression) {
        l.e(longProgression, "<this>");
        if (longProgression.isEmpty()) {
            throw new NoSuchElementException("Progression " + longProgression + " is empty.");
        }
        return longProgression.getFirst();
    }

    public static final char first(CharProgression charProgression) {
        l.e(charProgression, "<this>");
        if (charProgression.isEmpty()) {
            throw new NoSuchElementException("Progression " + charProgression + " is empty.");
        }
        return charProgression.getFirst();
    }

    public static final Integer firstOrNull(IntProgression intProgression) {
        l.e(intProgression, "<this>");
        if (intProgression.isEmpty()) {
            return null;
        }
        return Integer.valueOf(intProgression.getFirst());
    }

    public static final Long firstOrNull(LongProgression longProgression) {
        l.e(longProgression, "<this>");
        if (longProgression.isEmpty()) {
            return null;
        }
        return Long.valueOf(longProgression.getFirst());
    }

    public static final Character firstOrNull(CharProgression charProgression) {
        l.e(charProgression, "<this>");
        if (charProgression.isEmpty()) {
            return null;
        }
        return Character.valueOf(charProgression.getFirst());
    }

    public static final int last(IntProgression intProgression) {
        l.e(intProgression, "<this>");
        if (intProgression.isEmpty()) {
            throw new NoSuchElementException("Progression " + intProgression + " is empty.");
        }
        return intProgression.getLast();
    }

    public static final long last(LongProgression longProgression) {
        l.e(longProgression, "<this>");
        if (longProgression.isEmpty()) {
            throw new NoSuchElementException("Progression " + longProgression + " is empty.");
        }
        return longProgression.getLast();
    }

    public static final char last(CharProgression charProgression) {
        l.e(charProgression, "<this>");
        if (charProgression.isEmpty()) {
            throw new NoSuchElementException("Progression " + charProgression + " is empty.");
        }
        return charProgression.getLast();
    }

    public static final Integer lastOrNull(IntProgression intProgression) {
        l.e(intProgression, "<this>");
        if (intProgression.isEmpty()) {
            return null;
        }
        return Integer.valueOf(intProgression.getLast());
    }

    public static final Long lastOrNull(LongProgression longProgression) {
        l.e(longProgression, "<this>");
        if (longProgression.isEmpty()) {
            return null;
        }
        return Long.valueOf(longProgression.getLast());
    }

    public static final Character lastOrNull(CharProgression charProgression) {
        l.e(charProgression, "<this>");
        if (charProgression.isEmpty()) {
            return null;
        }
        return Character.valueOf(charProgression.getLast());
    }

    private static final int random(IntRange intRange) {
        l.e(intRange, "<this>");
        return RangesKt.random(intRange, (Random) ZeusTransformUtils.preCheckCast(Random.a, Random.class, "com.byted.broadcast.lite"));
    }

    private static final long random(LongRange longRange) {
        l.e(longRange, "<this>");
        return RangesKt.random(longRange, (Random) ZeusTransformUtils.preCheckCast(Random.a, Random.class, "com.byted.broadcast.lite"));
    }

    private static final char random(CharRange charRange) {
        l.e(charRange, "<this>");
        return RangesKt.random(charRange, (Random) ZeusTransformUtils.preCheckCast(Random.a, Random.class, "com.byted.broadcast.lite"));
    }

    public static final int random(IntRange intRange, Random random) {
        l.e(intRange, "<this>");
        l.e(random, "random");
        try {
            return RandomKt.nextInt(random, intRange);
        } catch (IllegalArgumentException e2) {
            throw new NoSuchElementException(e2.getMessage());
        }
    }

    public static final long random(LongRange longRange, Random random) {
        l.e(longRange, "<this>");
        l.e(random, "random");
        try {
            return RandomKt.nextLong(random, longRange);
        } catch (IllegalArgumentException e2) {
            throw new NoSuchElementException(e2.getMessage());
        }
    }

    public static final char random(CharRange charRange, Random random) {
        l.e(charRange, "<this>");
        l.e(random, "random");
        try {
            return (char) random.a((int) charRange.getFirst(), charRange.getLast() + 1);
        } catch (IllegalArgumentException e2) {
            throw new NoSuchElementException(e2.getMessage());
        }
    }

    private static final Integer randomOrNull(IntRange intRange) {
        l.e(intRange, "<this>");
        return RangesKt.randomOrNull(intRange, (Random) ZeusTransformUtils.preCheckCast(Random.a, Random.class, "com.byted.broadcast.lite"));
    }

    private static final Long randomOrNull(LongRange longRange) {
        l.e(longRange, "<this>");
        return RangesKt.randomOrNull(longRange, (Random) ZeusTransformUtils.preCheckCast(Random.a, Random.class, "com.byted.broadcast.lite"));
    }

    private static final Character randomOrNull(CharRange charRange) {
        l.e(charRange, "<this>");
        return RangesKt.randomOrNull(charRange, (Random) ZeusTransformUtils.preCheckCast(Random.a, Random.class, "com.byted.broadcast.lite"));
    }

    public static final Integer randomOrNull(IntRange intRange, Random random) {
        l.e(intRange, "<this>");
        l.e(random, "random");
        if (intRange.isEmpty()) {
            return null;
        }
        return Integer.valueOf(RandomKt.nextInt(random, intRange));
    }

    public static final Long randomOrNull(LongRange longRange, Random random) {
        l.e(longRange, "<this>");
        l.e(random, "random");
        if (longRange.isEmpty()) {
            return null;
        }
        return Long.valueOf(RandomKt.nextLong(random, longRange));
    }

    public static final Character randomOrNull(CharRange charRange, Random random) {
        l.e(charRange, "<this>");
        l.e(random, "random");
        if (charRange.isEmpty()) {
            return null;
        }
        return Character.valueOf((char) random.a((int) charRange.getFirst(), charRange.getLast() + 1));
    }

    private static final boolean contains(IntRange intRange, Integer num) {
        l.e(intRange, "<this>");
        return num != null && intRange.contains(num.intValue());
    }

    private static final boolean contains(LongRange longRange, Long l) {
        l.e(longRange, "<this>");
        return l != null && longRange.contains(l.longValue());
    }

    private static final boolean contains(CharRange charRange, Character ch) {
        l.e(charRange, "<this>");
        return ch != null && charRange.contains(ch.charValue());
    }

    public static final boolean intRangeContains(ClosedRange<Integer> closedRange, byte b) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(b), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean longRangeContains(ClosedRange<Long> closedRange, byte b) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(b), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean shortRangeContains(ClosedRange<Short> closedRange, byte b) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Short.valueOf(b), Comparable.class, "com.byted.broadcast.lite"));
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean doubleRangeContains(ClosedRange closedRange, byte b) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Double.valueOf(b), Comparable.class, "com.byted.broadcast.lite"));
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean floatRangeContains(ClosedRange closedRange, byte b) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Float.valueOf(b), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean intRangeContains(OpenEndRange<Integer> openEndRange, byte b) {
        OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
        l.e(openEndRange2, "<this>");
        return openEndRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(b), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean longRangeContains(OpenEndRange<Long> openEndRange, byte b) {
        OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
        l.e(openEndRange2, "<this>");
        return openEndRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(b), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean shortRangeContains(OpenEndRange<Short> openEndRange, byte b) {
        OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
        l.e(openEndRange2, "<this>");
        return openEndRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Short.valueOf(b), Comparable.class, "com.byted.broadcast.lite"));
    }

    private static final boolean contains(IntRange intRange, byte b) {
        l.e(intRange, "<this>");
        return RangesKt.intRangeContains((ClosedRange<Integer>) ZeusTransformUtils.preCheckCast(intRange, ClosedRange.class, "com.byted.broadcast.lite"), b);
    }

    private static final boolean contains(LongRange longRange, byte b) {
        l.e(longRange, "<this>");
        return RangesKt.longRangeContains((ClosedRange<Long>) ZeusTransformUtils.preCheckCast(longRange, ClosedRange.class, "com.byted.broadcast.lite"), b);
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean intRangeContains(ClosedRange closedRange, double d2) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        Integer intExactOrNull = RangesKt.toIntExactOrNull(d2);
        if (intExactOrNull != null) {
            return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(intExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean longRangeContains(ClosedRange closedRange, double d2) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        Long longExactOrNull = RangesKt.toLongExactOrNull(d2);
        if (longExactOrNull != null) {
            return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(longExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean byteRangeContains(ClosedRange closedRange, double d2) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        Byte byteExactOrNull = RangesKt.toByteExactOrNull(d2);
        if (byteExactOrNull != null) {
            return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(byteExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean shortRangeContains(ClosedRange closedRange, double d2) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        Short shortExactOrNull = RangesKt.toShortExactOrNull(d2);
        if (shortExactOrNull != null) {
            return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(shortExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    public static final boolean floatRangeContains(ClosedRange<Float> closedRange, double d2) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Float.valueOf((float) d2), Comparable.class, "com.byted.broadcast.lite"));
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean intRangeContains(ClosedRange closedRange, float f2) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        Integer intExactOrNull = RangesKt.toIntExactOrNull(f2);
        if (intExactOrNull != null) {
            return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(intExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean longRangeContains(ClosedRange closedRange, float f2) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        Long longExactOrNull = RangesKt.toLongExactOrNull(f2);
        if (longExactOrNull != null) {
            return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(longExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean byteRangeContains(ClosedRange closedRange, float f2) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        Byte byteExactOrNull = RangesKt.toByteExactOrNull(f2);
        if (byteExactOrNull != null) {
            return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(byteExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean shortRangeContains(ClosedRange closedRange, float f2) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        Short shortExactOrNull = RangesKt.toShortExactOrNull(f2);
        if (shortExactOrNull != null) {
            return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(shortExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    public static final boolean doubleRangeContains(ClosedRange<Double> closedRange, float f2) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Double.valueOf(f2), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean doubleRangeContains(OpenEndRange<Double> openEndRange, float f2) {
        OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
        l.e(openEndRange2, "<this>");
        return openEndRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Double.valueOf(f2), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean longRangeContains(ClosedRange<Long> closedRange, int i) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(i), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean byteRangeContains(ClosedRange<Byte> closedRange, int i) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        Byte byteExactOrNull = RangesKt.toByteExactOrNull(i);
        if (byteExactOrNull != null) {
            return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(byteExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    public static final boolean shortRangeContains(ClosedRange<Short> closedRange, int i) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        Short shortExactOrNull = RangesKt.toShortExactOrNull(i);
        if (shortExactOrNull != null) {
            return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(shortExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean doubleRangeContains(ClosedRange closedRange, int i) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Double.valueOf(i), Comparable.class, "com.byted.broadcast.lite"));
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean floatRangeContains(ClosedRange closedRange, int i) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Float.valueOf(i), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean longRangeContains(OpenEndRange<Long> openEndRange, int i) {
        OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
        l.e(openEndRange2, "<this>");
        return openEndRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(i), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean byteRangeContains(OpenEndRange<Byte> openEndRange, int i) {
        OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
        l.e(openEndRange2, "<this>");
        Byte byteExactOrNull = RangesKt.toByteExactOrNull(i);
        if (byteExactOrNull != null) {
            return openEndRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(byteExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    public static final boolean shortRangeContains(OpenEndRange<Short> openEndRange, int i) {
        OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
        l.e(openEndRange2, "<this>");
        Short shortExactOrNull = RangesKt.toShortExactOrNull(i);
        if (shortExactOrNull != null) {
            return openEndRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(shortExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    private static final boolean contains(LongRange longRange, int i) {
        l.e(longRange, "<this>");
        return RangesKt.longRangeContains((ClosedRange<Long>) ZeusTransformUtils.preCheckCast(longRange, ClosedRange.class, "com.byted.broadcast.lite"), i);
    }

    public static final boolean intRangeContains(ClosedRange<Integer> closedRange, long j) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        Integer intExactOrNull = RangesKt.toIntExactOrNull(j);
        if (intExactOrNull != null) {
            return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(intExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    public static final boolean byteRangeContains(ClosedRange<Byte> closedRange, long j) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        Byte byteExactOrNull = RangesKt.toByteExactOrNull(j);
        if (byteExactOrNull != null) {
            return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(byteExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    public static final boolean shortRangeContains(ClosedRange<Short> closedRange, long j) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        Short shortExactOrNull = RangesKt.toShortExactOrNull(j);
        if (shortExactOrNull != null) {
            return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(shortExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean doubleRangeContains(ClosedRange closedRange, long j) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Double.valueOf(j), Comparable.class, "com.byted.broadcast.lite"));
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean floatRangeContains(ClosedRange closedRange, long j) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Float.valueOf((float) j), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean intRangeContains(OpenEndRange<Integer> openEndRange, long j) {
        OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
        l.e(openEndRange2, "<this>");
        Integer intExactOrNull = RangesKt.toIntExactOrNull(j);
        if (intExactOrNull != null) {
            return openEndRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(intExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    public static final boolean byteRangeContains(OpenEndRange<Byte> openEndRange, long j) {
        OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
        l.e(openEndRange2, "<this>");
        Byte byteExactOrNull = RangesKt.toByteExactOrNull(j);
        if (byteExactOrNull != null) {
            return openEndRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(byteExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    public static final boolean shortRangeContains(OpenEndRange<Short> openEndRange, long j) {
        OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
        l.e(openEndRange2, "<this>");
        Short shortExactOrNull = RangesKt.toShortExactOrNull(j);
        if (shortExactOrNull != null) {
            return openEndRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(shortExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    private static final boolean contains(IntRange intRange, long j) {
        l.e(intRange, "<this>");
        return RangesKt.intRangeContains((ClosedRange<Integer>) ZeusTransformUtils.preCheckCast(intRange, ClosedRange.class, "com.byted.broadcast.lite"), j);
    }

    public static final boolean intRangeContains(ClosedRange<Integer> closedRange, short s) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(s), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean longRangeContains(ClosedRange<Long> closedRange, short s) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(s), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean byteRangeContains(ClosedRange<Byte> closedRange, short s) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        Byte byteExactOrNull = RangesKt.toByteExactOrNull(s);
        if (byteExactOrNull != null) {
            return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(byteExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean doubleRangeContains(ClosedRange closedRange, short s) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Double.valueOf(s), Comparable.class, "com.byted.broadcast.lite"));
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean floatRangeContains(ClosedRange closedRange, short s) {
        ClosedRange closedRange2 = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(closedRange2, "<this>");
        return closedRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Float.valueOf(s), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean intRangeContains(OpenEndRange<Integer> openEndRange, short s) {
        OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
        l.e(openEndRange2, "<this>");
        return openEndRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(s), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean longRangeContains(OpenEndRange<Long> openEndRange, short s) {
        OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
        l.e(openEndRange2, "<this>");
        return openEndRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(s), Comparable.class, "com.byted.broadcast.lite"));
    }

    public static final boolean byteRangeContains(OpenEndRange<Byte> openEndRange, short s) {
        OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
        l.e(openEndRange2, "<this>");
        Byte byteExactOrNull = RangesKt.toByteExactOrNull(s);
        if (byteExactOrNull != null) {
            return openEndRange2.contains((Comparable) ZeusTransformUtils.preCheckCast(byteExactOrNull, Comparable.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    private static final boolean contains(IntRange intRange, short s) {
        l.e(intRange, "<this>");
        return RangesKt.intRangeContains((ClosedRange<Integer>) ZeusTransformUtils.preCheckCast(intRange, ClosedRange.class, "com.byted.broadcast.lite"), s);
    }

    private static final boolean contains(LongRange longRange, short s) {
        l.e(longRange, "<this>");
        return RangesKt.longRangeContains((ClosedRange<Long>) ZeusTransformUtils.preCheckCast(longRange, ClosedRange.class, "com.byted.broadcast.lite"), s);
    }

    public static final IntProgression downTo(int i, byte b) {
        return IntProgression.INSTANCE.fromClosedRange(i, b, -1);
    }

    public static final LongProgression downTo(long j, byte b) {
        return LongProgression.INSTANCE.fromClosedRange(j, b, -1L);
    }

    public static final IntProgression downTo(byte b, byte b2) {
        return IntProgression.INSTANCE.fromClosedRange(b, b2, -1);
    }

    public static final IntProgression downTo(short s, byte b) {
        return IntProgression.INSTANCE.fromClosedRange(s, b, -1);
    }

    public static final CharProgression downTo(char c, char c2) {
        return CharProgression.INSTANCE.fromClosedRange(c, c2, -1);
    }

    public static final IntProgression downTo(int i, int i2) {
        return IntProgression.INSTANCE.fromClosedRange(i, i2, -1);
    }

    public static final LongProgression downTo(long j, int i) {
        return LongProgression.INSTANCE.fromClosedRange(j, i, -1L);
    }

    public static final IntProgression downTo(byte b, int i) {
        return IntProgression.INSTANCE.fromClosedRange(b, i, -1);
    }

    public static final IntProgression downTo(short s, int i) {
        return IntProgression.INSTANCE.fromClosedRange(s, i, -1);
    }

    public static final LongProgression downTo(int i, long j) {
        return LongProgression.INSTANCE.fromClosedRange(i, j, -1L);
    }

    public static final LongProgression downTo(long j, long j2) {
        return LongProgression.INSTANCE.fromClosedRange(j, j2, -1L);
    }

    public static final LongProgression downTo(byte b, long j) {
        return LongProgression.INSTANCE.fromClosedRange(b, j, -1L);
    }

    public static final LongProgression downTo(short s, long j) {
        return LongProgression.INSTANCE.fromClosedRange(s, j, -1L);
    }

    public static final IntProgression downTo(int i, short s) {
        return IntProgression.INSTANCE.fromClosedRange(i, s, -1);
    }

    public static final LongProgression downTo(long j, short s) {
        return LongProgression.INSTANCE.fromClosedRange(j, s, -1L);
    }

    public static final IntProgression downTo(byte b, short s) {
        return IntProgression.INSTANCE.fromClosedRange(b, s, -1);
    }

    public static final IntProgression downTo(short s, short s2) {
        return IntProgression.INSTANCE.fromClosedRange(s, s2, -1);
    }

    private static final IntRange rangeUntil(int i, byte b) {
        return RangesKt.until(i, b);
    }

    private static final LongRange rangeUntil(long j, byte b) {
        return RangesKt.until(j, b);
    }

    private static final IntRange rangeUntil(byte b, byte b2) {
        return RangesKt.until(b, b2);
    }

    private static final IntRange rangeUntil(short s, byte b) {
        return RangesKt.until(s, b);
    }

    private static final CharRange rangeUntil(char c, char c2) {
        return RangesKt.until(c, c2);
    }

    private static final IntRange rangeUntil(int i, int i2) {
        return RangesKt.until(i, i2);
    }

    private static final LongRange rangeUntil(long j, int i) {
        return RangesKt.until(j, i);
    }

    private static final IntRange rangeUntil(byte b, int i) {
        return RangesKt.until(b, i);
    }

    private static final IntRange rangeUntil(short s, int i) {
        return RangesKt.until(s, i);
    }

    private static final LongRange rangeUntil(int i, long j) {
        return RangesKt.until(i, j);
    }

    private static final LongRange rangeUntil(long j, long j2) {
        return RangesKt.until(j, j2);
    }

    private static final LongRange rangeUntil(byte b, long j) {
        return RangesKt.until(b, j);
    }

    private static final LongRange rangeUntil(short s, long j) {
        return RangesKt.until(s, j);
    }

    private static final IntRange rangeUntil(int i, short s) {
        return RangesKt.until(i, s);
    }

    private static final LongRange rangeUntil(long j, short s) {
        return RangesKt.until(j, s);
    }

    private static final IntRange rangeUntil(byte b, short s) {
        return RangesKt.until(b, s);
    }

    private static final IntRange rangeUntil(short s, short s2) {
        return RangesKt.until(s, s2);
    }

    public static final IntProgression reversed(IntProgression intProgression) {
        l.e(intProgression, "<this>");
        return IntProgression.INSTANCE.fromClosedRange(intProgression.getLast(), intProgression.getFirst(), -intProgression.getStep());
    }

    public static final LongProgression reversed(LongProgression longProgression) {
        l.e(longProgression, "<this>");
        return LongProgression.INSTANCE.fromClosedRange(longProgression.getLast(), longProgression.getFirst(), -longProgression.getStep());
    }

    public static final CharProgression reversed(CharProgression charProgression) {
        l.e(charProgression, "<this>");
        return CharProgression.INSTANCE.fromClosedRange(charProgression.getLast(), charProgression.getFirst(), -charProgression.getStep());
    }

    public static final IntProgression step(IntProgression intProgression, int i) {
        l.e(intProgression, "<this>");
        RangesKt.checkStepIsPositive(i > 0, (Number) ZeusTransformUtils.preCheckCast(Integer.valueOf(i), Number.class, "com.byted.broadcast.lite"));
        IntProgression.Companion companion = IntProgression.INSTANCE;
        int first = intProgression.getFirst();
        int last = intProgression.getLast();
        if (intProgression.getStep() <= 0) {
            i = -i;
        }
        return companion.fromClosedRange(first, last, i);
    }

    public static final LongProgression step(LongProgression longProgression, long j) {
        l.e(longProgression, "<this>");
        RangesKt.checkStepIsPositive(j > 0, (Number) ZeusTransformUtils.preCheckCast(Long.valueOf(j), Number.class, "com.byted.broadcast.lite"));
        LongProgression.Companion companion = LongProgression.INSTANCE;
        long first = longProgression.getFirst();
        long last = longProgression.getLast();
        if (longProgression.getStep() <= 0) {
            j = -j;
        }
        return companion.fromClosedRange(first, last, j);
    }

    public static final CharProgression step(CharProgression charProgression, int i) {
        l.e(charProgression, "<this>");
        RangesKt.checkStepIsPositive(i > 0, (Number) ZeusTransformUtils.preCheckCast(Integer.valueOf(i), Number.class, "com.byted.broadcast.lite"));
        CharProgression.Companion companion = CharProgression.INSTANCE;
        char first = charProgression.getFirst();
        char last = charProgression.getLast();
        if (charProgression.getStep() <= 0) {
            i = -i;
        }
        return companion.fromClosedRange(first, last, i);
    }

    public static final Byte toByteExactOrNull(int i) {
        if (new IntRange(-128, 127).contains(i)) {
            return Byte.valueOf((byte) i);
        }
        return null;
    }

    public static final Byte toByteExactOrNull(long j) {
        if (new LongRange(-128L, 127L).contains(j)) {
            return Byte.valueOf((byte) j);
        }
        return null;
    }

    public static final Byte toByteExactOrNull(short s) {
        if (RangesKt.intRangeContains((ClosedRange<Integer>) ZeusTransformUtils.preCheckCast(new IntRange(-128, 127), ClosedRange.class, "com.byted.broadcast.lite"), s)) {
            return Byte.valueOf((byte) s);
        }
        return null;
    }

    public static final Byte toByteExactOrNull(double d2) {
        boolean z = false;
        if (-128.0d <= d2 && d2 <= 127.0d) {
            z = true;
        }
        if (z) {
            return Byte.valueOf((byte) d2);
        }
        return null;
    }

    public static final Byte toByteExactOrNull(float f2) {
        boolean z = false;
        if (-128.0f <= f2 && f2 <= 127.0f) {
            z = true;
        }
        if (z) {
            return Byte.valueOf((byte) f2);
        }
        return null;
    }

    public static final Integer toIntExactOrNull(long j) {
        if (new LongRange(-2147483648L, 2147483647L).contains(j)) {
            return Integer.valueOf((int) j);
        }
        return null;
    }

    public static final Integer toIntExactOrNull(double d2) {
        boolean z = false;
        if (-2.147483648E9d <= d2 && d2 <= 2.147483647E9d) {
            z = true;
        }
        if (z) {
            return Integer.valueOf((int) d2);
        }
        return null;
    }

    public static final Integer toIntExactOrNull(float f2) {
        boolean z = false;
        if (-2.14748365E9f <= f2 && f2 <= 2.14748365E9f) {
            z = true;
        }
        if (z) {
            return Integer.valueOf((int) f2);
        }
        return null;
    }

    public static final Long toLongExactOrNull(double d2) {
        boolean z = false;
        if (-9.223372036854776E18d <= d2 && d2 <= 9.223372036854776E18d) {
            z = true;
        }
        if (z) {
            return Long.valueOf((long) d2);
        }
        return null;
    }

    public static final Long toLongExactOrNull(float f2) {
        boolean z = false;
        if (-9.223372E18f <= f2 && f2 <= 9.223372E18f) {
            z = true;
        }
        if (z) {
            return Long.valueOf(f2);
        }
        return null;
    }

    public static final Short toShortExactOrNull(int i) {
        if (new IntRange(-32768, 32767).contains(i)) {
            return Short.valueOf((short) i);
        }
        return null;
    }

    public static final Short toShortExactOrNull(long j) {
        if (new LongRange(-32768L, 32767L).contains(j)) {
            return Short.valueOf((short) j);
        }
        return null;
    }

    public static final Short toShortExactOrNull(double d2) {
        boolean z = false;
        if (-32768.0d <= d2 && d2 <= 32767.0d) {
            z = true;
        }
        if (z) {
            return Short.valueOf((short) d2);
        }
        return null;
    }

    public static final Short toShortExactOrNull(float f2) {
        boolean z = false;
        if (-32768.0f <= f2 && f2 <= 32767.0f) {
            z = true;
        }
        if (z) {
            return Short.valueOf((short) f2);
        }
        return null;
    }

    public static final IntRange until(int i, byte b) {
        return new IntRange(i, b - 1);
    }

    public static final LongRange until(long j, byte b) {
        return new LongRange(j, b - 1);
    }

    public static final IntRange until(byte b, byte b2) {
        return new IntRange(b, b2 - 1);
    }

    public static final IntRange until(short s, byte b) {
        return new IntRange(s, b - 1);
    }

    public static final CharRange until(char c, char c2) {
        return l.a((int) c2, 0) <= 0 ? CharRange.INSTANCE.getEMPTY() : new CharRange(c, (char) (c2 - 1));
    }

    public static final IntRange until(int i, int i2) {
        if (i2 <= Integer.MIN_VALUE) {
            return IntRange.INSTANCE.getEMPTY();
        }
        return new IntRange(i, i2 - 1);
    }

    public static final LongRange until(long j, int i) {
        return new LongRange(j, i - 1);
    }

    public static final IntRange until(byte b, int i) {
        if (i <= Integer.MIN_VALUE) {
            return IntRange.INSTANCE.getEMPTY();
        }
        return new IntRange(b, i - 1);
    }

    public static final IntRange until(short s, int i) {
        if (i <= Integer.MIN_VALUE) {
            return IntRange.INSTANCE.getEMPTY();
        }
        return new IntRange(s, i - 1);
    }

    public static final LongRange until(int i, long j) {
        if (j <= Long.MIN_VALUE) {
            return LongRange.INSTANCE.getEMPTY();
        }
        return new LongRange(i, j - 1);
    }

    public static final LongRange until(long j, long j2) {
        if (j2 <= Long.MIN_VALUE) {
            return LongRange.INSTANCE.getEMPTY();
        }
        return new LongRange(j, j2 - 1);
    }

    public static final LongRange until(byte b, long j) {
        if (j <= Long.MIN_VALUE) {
            return LongRange.INSTANCE.getEMPTY();
        }
        return new LongRange(b, j - 1);
    }

    public static final LongRange until(short s, long j) {
        if (j <= Long.MIN_VALUE) {
            return LongRange.INSTANCE.getEMPTY();
        }
        return new LongRange(s, j - 1);
    }

    public static final IntRange until(int i, short s) {
        return new IntRange(i, s - 1);
    }

    public static final LongRange until(long j, short s) {
        return new LongRange(j, s - 1);
    }

    public static final IntRange until(byte b, short s) {
        return new IntRange(b, s - 1);
    }

    public static final IntRange until(short s, short s2) {
        return new IntRange(s, s2 - 1);
    }

    public static final <T extends Comparable<? super T>> T coerceAtLeast(T t, T t2) {
        T t3 = (T) ZeusTransformUtils.wrapperContextForParams(t, Comparable.class, "com.byted.broadcast.lite");
        T minimumValue = (T) ZeusTransformUtils.wrapperContextForParams(t2, Comparable.class, "com.byted.broadcast.lite");
        l.e(t3, "<this>");
        l.e(minimumValue, "minimumValue");
        return t3.compareTo(minimumValue) < 0 ? minimumValue : t3;
    }

    public static final <T extends Comparable<? super T>> T coerceAtMost(T t, T t2) {
        T t3 = (T) ZeusTransformUtils.wrapperContextForParams(t, Comparable.class, "com.byted.broadcast.lite");
        T maximumValue = (T) ZeusTransformUtils.wrapperContextForParams(t2, Comparable.class, "com.byted.broadcast.lite");
        l.e(t3, "<this>");
        l.e(maximumValue, "maximumValue");
        return t3.compareTo(maximumValue) > 0 ? maximumValue : t3;
    }

    public static final <T extends Comparable<? super T>> T coerceIn(T t, T t2, T t3) {
        T t4 = (T) ZeusTransformUtils.wrapperContextForParams(t, Comparable.class, "com.byted.broadcast.lite");
        T t5 = (T) ZeusTransformUtils.wrapperContextForParams(t2, Comparable.class, "com.byted.broadcast.lite");
        T t6 = (T) ZeusTransformUtils.wrapperContextForParams(t3, Comparable.class, "com.byted.broadcast.lite");
        l.e(t4, "<this>");
        if (t5 != null && t6 != null) {
            if (t5.compareTo(t6) > 0) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + t6 + " is less than minimum " + t5 + '.');
            }
            if (t4.compareTo(t5) < 0) {
                return t5;
            }
            if (t4.compareTo(t6) > 0) {
                return t6;
            }
        } else {
            if (t5 != null && t4.compareTo(t5) < 0) {
                return t5;
            }
            if (t6 != null && t4.compareTo(t6) > 0) {
                return t6;
            }
        }
        return t4;
    }

    public static final byte coerceIn(byte b, byte b2, byte b3) {
        if (b2 <= b3) {
            return b < b2 ? b2 : b > b3 ? b3 : b;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) b3) + " is less than minimum " + ((int) b2) + '.');
    }

    public static final short coerceIn(short s, short s2, short s3) {
        if (s2 <= s3) {
            return s < s2 ? s2 : s > s3 ? s3 : s;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) s3) + " is less than minimum " + ((int) s2) + '.');
    }

    public static final int coerceIn(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static final long coerceIn(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    public static final float coerceIn(float f2, float f3, float f4) {
        if (f3 <= f4) {
            return f2 < f3 ? f3 : f2 > f4 ? f4 : f2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f4 + " is less than minimum " + f3 + '.');
    }

    public static final double coerceIn(double d2, double d3, double d4) {
        if (d3 <= d4) {
            return d2 < d3 ? d3 : d2 > d4 ? d4 : d2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d4 + " is less than minimum " + d3 + '.');
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends Comparable<? super T>> T coerceIn(T t, ClosedFloatingPointRange<T> closedFloatingPointRange) {
        T t2 = (T) ZeusTransformUtils.wrapperContextForParams(t, Comparable.class, "com.byted.broadcast.lite");
        ClosedFloatingPointRange range = (ClosedFloatingPointRange) ZeusTransformUtils.wrapperContextForParams(closedFloatingPointRange, ClosedFloatingPointRange.class, "com.byted.broadcast.lite");
        l.e(t2, "<this>");
        l.e(range, "range");
        if (!range.isEmpty()) {
            return (!range.lessThanOrEquals(t2, range.getStart()) || range.lessThanOrEquals(range.getStart(), t2)) ? (!range.lessThanOrEquals(range.getEndInclusive(), t2) || range.lessThanOrEquals(t2, range.getEndInclusive())) ? t2 : (T) range.getEndInclusive() : (T) range.getStart();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    public static final <T extends Comparable<? super T>> T coerceIn(T t, ClosedRange<T> closedRange) {
        T t2 = (T) ZeusTransformUtils.wrapperContextForParams(t, Comparable.class, "com.byted.broadcast.lite");
        ClosedRange range = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(t2, "<this>");
        l.e(range, "range");
        if (ZeusTransformUtils.instanceOf(range, ClosedFloatingPointRange.class)) {
            return (T) RangesKt.coerceIn((Comparable) t2, (ClosedFloatingPointRange) ZeusTransformUtils.preCheckCast(range, ClosedFloatingPointRange.class, "com.byted.broadcast.lite"));
        }
        if (!range.isEmpty()) {
            return t2.compareTo(range.getStart()) < 0 ? (T) range.getStart() : t2.compareTo(range.getEndInclusive()) > 0 ? (T) range.getEndInclusive() : t2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    public static final int coerceIn(int i, ClosedRange<Integer> closedRange) {
        ClosedRange range = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(range, "range");
        if (ZeusTransformUtils.instanceOf(range, ClosedFloatingPointRange.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(RangesKt.coerceIn((Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(i), Comparable.class, "com.byted.broadcast.lite"), (ClosedFloatingPointRange<Comparable>) ZeusTransformUtils.preCheckCast(range, ClosedFloatingPointRange.class, "com.byted.broadcast.lite")), Number.class, "com.byted.broadcast.lite")).intValue();
        }
        if (!range.isEmpty()) {
            return i < ((Number) ZeusTransformUtils.preCheckCast(range.getStart(), Number.class, "com.byted.broadcast.lite")).intValue() ? ((Number) ZeusTransformUtils.preCheckCast(range.getStart(), Number.class, "com.byted.broadcast.lite")).intValue() : i > ((Number) ZeusTransformUtils.preCheckCast(range.getEndInclusive(), Number.class, "com.byted.broadcast.lite")).intValue() ? ((Number) ZeusTransformUtils.preCheckCast(range.getEndInclusive(), Number.class, "com.byted.broadcast.lite")).intValue() : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    public static final long coerceIn(long j, ClosedRange<Long> closedRange) {
        ClosedRange range = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(range, "range");
        if (ZeusTransformUtils.instanceOf(range, ClosedFloatingPointRange.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(RangesKt.coerceIn((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(j), Comparable.class, "com.byted.broadcast.lite"), (ClosedFloatingPointRange<Comparable>) ZeusTransformUtils.preCheckCast(range, ClosedFloatingPointRange.class, "com.byted.broadcast.lite")), Number.class, "com.byted.broadcast.lite")).longValue();
        }
        if (!range.isEmpty()) {
            return j < ((Number) ZeusTransformUtils.preCheckCast(range.getStart(), Number.class, "com.byted.broadcast.lite")).longValue() ? ((Number) ZeusTransformUtils.preCheckCast(range.getStart(), Number.class, "com.byted.broadcast.lite")).longValue() : j > ((Number) ZeusTransformUtils.preCheckCast(range.getEndInclusive(), Number.class, "com.byted.broadcast.lite")).longValue() ? ((Number) ZeusTransformUtils.preCheckCast(range.getEndInclusive(), Number.class, "com.byted.broadcast.lite")).longValue() : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }
}
