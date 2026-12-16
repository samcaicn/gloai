package android.media;

import android.content.Context;
import android.content.res.OplusThemeResources;
import android.media.IAudioService;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.atlas.OplusAtlasEventDefine;
import com.oplus.atlas.OplusAtlasManager;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.util.OplusResolverIntentUtil;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AudioManagerExtImpl implements IAudioManagerExt {
    private static final int ADJUST_LOWER = -1;
    private static final int ADJUST_MUTE = -100;
    private static final int ADJUST_RAISE = 1;
    private static final int ADJUST_SAME = 0;
    private static final int ADJUST_UNMUTE = 100;
    private static final String AJSP_INTERFACE_NAME = "adjustStreamVolumePermission";
    private static final String ATLAS_PACKAGE_NAME = "com.oplus.atlas";
    private static final String AUDIO_PARAMETER_KEY_OPLUS_OCAR_MODE = "ocar_mode";
    private static final String AUDIO_PARAMETER_KEY_OPLUS_SET_VC_DOWNLINK_MUTE = "OPLUS_VC_DOWNLINK_MUTE_MODE";
    private static final String AUDIO_PARAMETER_KEY_OPLUS_TRANSFER_MODE = "transfer_mode";
    private static final String CONTROL_MODULE_NAME = "control";
    private static final String CONTROL_PACKAGE_NAME = "adjustStreamVolume";
    private static final String CUSTOMIZE_COREAPP_PACKAGE_NAME = "com.oplus.customize.coreapp";
    private static final int EVENT_ID_PLAYBACK_SILENCE_INFO = 10015;
    private static final String GAME_MODE_SWITCH = "gamemodeSwitch";
    private static final String INCALLUI_PACKAGE_NAME = "com.android.incallui";
    private static final String IN_CALL_MUSIC_SESSION_KEY = "incall_music_sessionId";
    private static final String KEY_AOSP_ROTATION = "rotation";
    private static final String KEY_OPLUS_EXAUDIOFOCUS_ENABLE = "oplus_exaudiofocus_enable";
    private static final int MIN_CALL_INTERVAL_TIME = 40;
    private static final String OCAR_SERVICE_PACKAGE_NAME = "com.oplus.ocar";
    private static final String OPLUS_CAST_PACKAGE_NAME = "com.oplus.cast";
    private static final String OPLUS_EXSYSTEM_PACKAGE_NAME = "com.oplus.exsystemservice";
    private static final String OPLUS_GAMES_PACKAGE_NAME = "com.oplus.games";
    private static final String OPLUS_SET_TRACKVOLUME = "OPLUS_AUDIO_SET_TRACKVOLUME";
    private static final String OPLUS_SYSTEMUI_PACKAGE_NAME = "com.android.systemui";
    private static final String PARAMETER_SUPER_VOLUME = "super_volume";
    private static final String PLAYBACK_CAPTURE_UID = "playbackCaptureUid";
    private static final int RINGER_MODE_SILENT = 0;
    private static final String SPEAKER_MUTE_CMD = "speaker_mute";
    private static final String SPEECHASSIST_PACKAGE_NAME = "com.heytap.speechassist";
    private static final int STEPLESS_VOLUME_INDEX_MAX_LOWER_BOUND = 100;
    private static final int STEPLESS_VOLUME_SCALE_FACTOR = 10;
    private static final String TAG = "AudioManagerExtImpl";
    private static final String UPDATE_APPVOLUME_TO_AUDIOSERVER = "update_appvolume_to_audioserver";
    private static final String UPDATE_VOICE_CALL_NC_STATE = "update_voice_call_nc_state";
    private static final String mDebugkeyValuePairs = "OPLUS_AUDIO_SET_DEBUG_LOG";
    private static final String mDebugkeyValuePairsOff = "off";
    private static final String mDebugkeyValuePairsOn = "on";
    private static final String mDumpkeyAudioDumpAAudio = "vendor.aaudio.pcm";
    private static final String mDumpkeyAudioDumpDrc = "vendor.af.mixer.drc.pcm";
    private static final String mDumpkeyAudioDumpEffect = "vendor.af.effect.pcm";
    private static final String mDumpkeyAudioDumpMixer = "vendor.af.mixer.pcm";
    private static final String mDumpkeyAudioDumpMixerEnd = "vendor.af.mixer.end.pcm";
    private static final String mDumpkeyAudioDumpOffload = "vendor.af.offload.write.raw";
    private static final String mDumpkeyAudioDumpRecord = "vendor.af.record.dump.pcm";
    private static final String mDumpkeyAudioDumpResampler = "vendor.af.resampler.pcm";
    private static final String mDumpkeyAudioDumpTrack = "vendor.af.track.pcm";
    private static final String mDumpkeyValuePairs = "pcm_dump";
    private static final String mDumpkeyValuePairsMtkOn = "1";
    private static final String mDumpkeyValuePairsOff = "0";
    private static final String mDumpkeyValuePairsQcomOn = "2047";
    private static AudioManagerExtImpl sInstance;
    private static IAudioService sService;
    private boolean mOplusGameRunBackgroundSupported;
    private boolean mOplusMultiAppVolumeAdjustSupported;
    public static boolean mDebugLog = false;
    private static final String VDC_SERVICE_PACKAGE_NAME = "com.oplus.vdc";
    private static final String[] LimitGetStreamVolumePackageName = {"com.tencent.mobileqq", "com.tencent.mtt", "com.tencent.mm", "com.o.AtlasTest", "com.google.android.youtube", "com.facebook.katana", "com.google.android.apps.youtube.music", "com.google.android.googlequicksearchbox", "com.instagram.android", "com.truecaller", OplusThemeResources.FRAMEWORK_PACKAGE, "com.miHoYo.hkrpg", "com.spotify.music", "com.twitter.android", "ahaflix.tv", "com.vkontakte.android", "com.vk.equals", "com.microsoft.appmanager", "com.tencent.KiHan", "com.jio.media.ondemand", "com.kiloo.subwaysurf", "com.hongsong.live.lite", "com.somestudio.lichvietnam", "com.whoyaho.tanghulu", "com.orangestudio.calendar", "net.froemling.bombsquad", "works.jubilee.timetree", "com.lonelycatgames.Xplore", "com.blackcat.u3", "funvent.tilepark", "in.okcredit.merchant", "in.cricketexchange.app.cricketexchange", "com.sofascore.results", "com.resultadosfutbol.mobile", "com.app.cricketapp", "com.odelance.ya", "bloodsugar.diabetes.pressuretraker", "com.cricgenix.live.cricket", "net.zedge.android", "com.whatsapp", "com.mast.status.video.edit", "revesoft.itelmobiledialer.dialer", "com.superbox.aos.drop2048", "com.screw.puzzle.nuts_android", "aculix.threadster.app", "com.arbelsolutions.BVRUltimate", "com.scores365", "com.italian.brainrot.addons.modsformcpe", "app.idous.voice", "com.cricketfastlive", "com.antivirus", "com.eyecon.global", "easynotes.notes.notepad.notebook.privatenotes.note", "com.winit.starnews.hin", "com.floweq.equalizer", "com.coloros.phonemanager", "com.easy.currency.extra.androary", "com.video.fun.app", "com.eterno", "com.vmb.lichvannien.new2018", "com.korrisoft.voice.recorder", "and.brainworks.holeemall", "com.life360.android.safetymapd", "com.titan.fastrack.reflex", "com.czw.freefit", "com.fyxtech.muslim", "com.picsart.studio", "com.pinterest", "com.weezerlite.and", "com.adobe.reader", "com.revesoft.itelmobiledialer.dialer", "com.android.chrome", "in.mohalla.video", "com.lazygeniouz.saveit", "com.voixme.d4d", "im.thebot.messenger", "com.andi.alquran.id", "com.free.mahjong.classic.puzzlegame", "com.vng.playtogether", "com.zyhwplatform.shortplay", "com.zb.sph.zaobaosingapore", "racearena.io", "com.blacklightsw.ludo", "com.tunupgames.aos.brickshit", "com.dkxqzbfkjt.pocketchess", "com.phonepe.app", "com.newmoonproduction.sunshineisland", "com.anish.creation_plan", "com.rabinpathak68.Lottery_Sambad_Pro", "com.a4akhilsudha.telugubiblelite", "com.ozn.busqueuee", "com.class10.ncertsolutions", "com.Rohit.IndianBikes", "io.gpscameramap.photostamp.locationtracker", "com.derekr.NoteCam", "com.inhigame.carrom.plus.offline", "com.calendar2019.hindicalendar", "com.billiards.shooting.ball.pool", "com.pccomputeramreli.Cash_Calc_Lite", "com.vpn.proxy.unblock.privatevpn.fastvpn.securevpn", "musicplayer.musicapps.music.mp3player", "com.snapchat.android", "com.comuto", "com.ashwhale.sepush.eskom", "cashbook.cashbook", "com.icaller.callscreen.dialer", "com.google.android.googlequicksearchbox:interactor", "com.facebook.orca", "com.netflix.mediaclient", "com.cv.docscanner", "com.toi.reader.activities", "de.wetteronline.wetterapp", "com.drikp.core", "gmms.mathrubhumi.basic", "com.mobirix.swipebrick2", "com.rapido.passenger", "com.electreps.electreps", "com.realbyteapps.moneymanagerfree", VDC_SERVICE_PACKAGE_NAME, "cn.wps.moffice_eng", "cris.org.in.prs.ima", "com.fugo.wow", "vivekagarwal.playwithdb", "com.note.todolist.noteapp", "com.videolite", "com.ezt.pdfreader.pdfviewer", "com.snaptube.premium", "com.audiomack", "com.microsoft.teams", "com.eterno.shortvideos", "com.flipkart.android", "com.domobile.applockwatcher", "com.recover.deletedmessages.directchat.webscan", "com.noisefit", "com.fingerheart.launcher.game.free.sdjws", "com.faceapp.faceretouch.aifaceeditor", "com.mapzonestudio.best.language.translator.dictionary", "np.com.nepalipatro", "com.netshort.abroad", "com.xgame.trafficmoto", "com.ibragunduz.applockpro", "com.callapp.contacts", "com.speedy.vpn", "com.q4u.autocallrecorder", "com.hdvoicerecorder.soundrecorder", "puzzle.coffe.match.rush.sort", "com.zhiliaoapp.musically", "com.fivestars.cafevpn", "com.excelliance.multiaccount", "com.instagram.barcelona", "com.oplus.themestore", "com.xgame.vehicleMaster3D", "com.ttxapps.onesyncv2", "com.paget96.batteryguru", "com.divum.MoneyControl", "com.confirmtkt.lite", "com.dubox.drive", "com.tfgco.games.sports.free.tennis.clash", "com.opex.makemyvideostatus", "com.DifLabs.Differences", "com.akapps.rccms", "com.neuralplay.android.twentynine", "com.fancyapp.qrcode.barcode.scanner.reader", "com.techburner.freshwalls", "com.Phone_Dialer", "com.sathishshanmugam.writetelugualphabets", "com.cooyostudio.marble.blast2", "beatmaker.edm.musicgames.pianofire2", "markergame.coffeestack", "com.hindi.radios", "com.rubygames.assassin", "com.radio.pocketfm", "com.google.android.apps.tachyon", "app.source.getcontact", "com.freejobalert", "com.instapro2.android", "video.clip.call.fake.chat.message.prank", "pranksounds.airhorn.haircut.fart.funnysounds", "com.hotplay.bricksballs", "sun.way2sms.hyd.com", "com.peake.hindicalender", "com.lipisoft.quickvpn", "com.nearme.instant.platform", "com.onegame.tictactoe.twoplayer", "com.juanhand.fast.cash.peso.loan.app", "com.maybank2u.life", "thiefgamestickmanpuzzle", "com.punch.prankster.puzzle.fwaes.free.launcher.fgsaw", "com.huiyun.care.viewerpro.googleplay", "com.class12.ncertbooks", "com.jio.myjio", "com.adobe.scan.android", "com.fanzetech.quran", "com.zapak.golmaaljunior", "free.os.jump.superbros.adventure.world", "com.myntra.android", "com.whereismytrain.android", "ball.sort.color.puz.game.puzzle", "com.newleaf.app.android.victor", "com.tangerine.live.cake", "com.eortv.eortvandroid", "com.stickman.warriors.stickwarriors.dragon.shadow.fight", "com.snake.io.slither.worms", "com.haegin.playtogether", "applock.lockapps.fingerprint.password.applocker", "com.mobond.mindicator", "stepcounter.pedometer.stepstracker", "com.noon.buyerapp", "dj.music.mixer.sound.effects", "com.zenthek.autozen", "call.recorder.automatic.acr", "com.cricbuzz.android", "droom.sleepIfUCan", "com.dywx.larkplayer", "storage.manager.ora", "air.br.com.megajogos.mobile", "com.cris.utsmobile", "photo.beauty.sticker.ar.camera", "com.tienlen.sanhoffline.tinn", "com.digitalchemy.calculator.freedecimal", "com.khushwant.sikhworld", "com.word.search.zen.word.find.puzzle.game", "com.phonepe.app.business", "alldocumentreader.officepdfwordexcel.hidoc", "com.rectfy.pdf", "com.lic.LICleader1", "game.genix.nuts.bolts.twisted.tangle.puzzle", "com.divum.ibn", "com.eliferun.music", "video.downloader.videodownloader", "free_translator.teen", "com.appsky.pedometer.stepcounter", "com.nbt.reader", "com.solitairetripeaks.masterdesign", "com.unicostudio.braintest", "downloader.video.download.free", "com.clock.deskclock.time.alarm", "com.gofiveglobal.fashion.dress.up", "manzil.islam.urdu", "octohide.vpn", "com.smartwidgetlabs.chatgpt", "com.bigcake.android.mahjongmatch", "net.oxdb.Celsius2", "com.rkayapps.financeindia", "com.daily.journal.diary.lock.mood.tracker.free", "com.gkfriend.gpsmapcameraeditor", "com.arumcomm.quickapplaunch", "com.goods.sorting.games.triple.match3d.puzzle", "com.offline.bible", "com.kutumb.android", "com.dropdom.blockpuzzle.hwwgame", "com.callbreak.hippo", "com.vpn.basiccalculator", "instasaver.videodownloader.photodownloader.repost", "wool.sort.jam.color.painting", "com.tranzmate", "com.ixigo.train.ixitrain", "com.ovelin.guitartuna", "com.pextor.batterychargeralarm", "spider.classic.solitaire.card.pgmaker", "io.supercent.linkedcubic", "com.myfitnesspal.android", "statussaver.statusdownloader.videodownloader", "ins.freevideodownload.pro", "com.macrovideo.v380pro", "com.feelcrafters.buspuzzle", "com.indymobileapp.document.scanner", "pdf.reader.pdfviewer.pdfeditor", "screen.mirroring.screenmirroring", "com.MadOut.BIG", "com.xvideostudio.videoeditorlite", "com.bigwinepot.nwdn.international", "com.androxus.playback", "in.marketpulse", "com.gamefeast.us.army.commando.survival.battlegrounds", "com.ikame.pdf.pdfreader.pdfviewer.editor", "live.citymall.customer.prod", "com.appsky.android.bloodpressure", "com.compass.digital.direction.qiblafinder.prayertimes", "com.coolmobilesolution.fastscannerfree", "com.moonactive.coinmaster", "com.merge6.mergeremove.goods", "com.cuvora.carinfo", "com.whatsapp.web.dual.app.scanner", "com.despdev.quitsmoking", "com.localweather.radar.climate", "com.mustardgames.impossiblecarstunts.taxi.car.driving", "happy.paint.coloring.color.number", "com.android.systemui", "com.darkmodeapps.gstcalculator", "com.duolingo", "com.unu.friends.card.games", "com.yolo.hiddenobjects", "com.soccer.score.star", "com.cricheroes.cricheroes.alpha", "com.jio.media.jiobeats", "com.nextwave.wcc2", "spider.solitaire.card.games.free.no.ads.klondike.solitare.patience.king", "com.phonewalls.stockwallpapers", "com.fusionmedia.investing", "find.hidden.object.out.difference.seek.scavenger.hunt.search.game", "com.flightradar24free", "com.ludo.king", "com.gpsmapcamera.geotagginglocationonphoto", "com.block.juggle", "com.rudrainfotech.cricketworldguru", "com.sattakingapp.guru_30", "com.alokmandavgane.hinducalendar", "com.gstarmc.android", "com.divinesoftech.calculator", "com.blueinklabs.investifystocks.free", "com.pdfreader.pdfviewer.fastpdfreader.pdf", "com.solutions.ncertbooks", "com.mobisystems.office", "com.olx.southasia", "music.videomaker.slideshow", "com.hindi.jagran.android.activity", "com.melon.drop.fruit.merge.master", "com.chess", "com.vincentb.MobControl", "com.musicgo.musicplayer.mp3.audio.player", "photo.gallery.photoeditor.photo.album", "cris.icms.ntes", "com.dsguru.a4satta4jodi", "in.voicetyping.tamil", "com.crypt.gram.puzz", "io.teslatech.callbreak", "nithra.tamilcalender", "com.ig.bus.out", "com.jrzheng.supervpnfree", "com.orange.kidspiano.music.songs", "com.kog.alarmclock", "facebook.video.downloader.savefrom.fb", "com.youmusic.magictiles", "com.filemanager.managefile.fileexplorer.fileextractor", "com.healthapplines.android.stepcounter", "com.pratilipi.mobile.android", "com.pccomputer.udhar_khata_book", "com.juanvision.eseecloud30", "com.forecast.weather.severe.wind", "and.mms.ezhuthani", "com.bbg.one.line.puzzle.games", "com.document.manager.filedocumentmanager", "com.mt.reader", "in.AajTak.headlines", "free.vpnindia.unlimited.fast.secure.proxy.turbo", "com.indian.openworld", "com.topshow", "com.everimaging.photoeffectstudio", "com.tinder", "in.swiggy.android", "com.instadownloader.instasave.igsave.ins", "in.mohalla.sharechat", "com.brainium.solitairefree", "com.jrzheng.supervpnpayment", "india.maharashtra.satbara", "com.zlinksoft.accountmanager", "instagram.video.downloader.story.saver.ig", "com.continuum.emi.calculator", "apps.driefcase.com", "media.music.musicplayer", "com.eco.note", "com.virtualmaze.offlinemapnavigationtracker", "com.chating.messages.chat.fun", "com.bytebox.find.devices.bluetooth", "com.ztnstudio.notepad", "com.sraoss.dmrc", "com.mxtech.videoplayer.online", "com.oakever.tiletrip", "kaagaz.scanner.docs.pdf", "vishow.musical.video.maker.editor", "com.trustedapp.pdfreaderpdfviewer", "de.motain.iliga", "com.aim2excel.maxliveline", "com.abm.dialdirect", "com.GybeGames.ColorBlockJam", "com.ig.screw.puzzle.nuts.botls", "com.rarextractor.zipopener.unzip.unrar", "com.stoneaxe.mechshooter.android", "kidultlovin.word.zen", "com.dinakaran.mobile.android", "com.crics.cricket11", "com.gamovation.chessclubpilot", "com.hindustan.hindinews", "com.smart.remote.control.androidtv", "com.frontrow.vlog", "com.actopolus.PixelDudeSandbox", "com.cardfeed.video_public", "freecell.solitaire.free.cardgame.king.spades.klondike.no.ads.pro.patience", "com.indianexpress.android", "com.gallery.albums.photomanager", "music.musicplayer", "com.officedocument.word.docx.document.viewer", "com.flashalert.flashlight.tools", "com.infiniplay.merge.fashion.romance.story", "zombie.survival.craft.z", "com.bitsmedia.android.muslimpro", "com.spinmasters.gratuite", "com.onlyfreeforu.allinonecalc", "com.tripledot.tile.blossom", "com.mobile.myeye", "com.infraware.office.link", "com.dddev.gallery.album.photo.editor", "com.dsguru.disawarguru", "at.ner.SolitaireKlondike", "com.code1.agecalculator", "ws.clockthevault", "com.fc.nut.screw.bolt.washer.fastener.puzzle", "com.spinreward.coinmasterspinlink.spinmaster", "games.onebutton.golfbattle", "block.puzzle.challenge.gem.stack", "com.allindiabullion", "swiftflyers.weightloss.workout.athome", "com.pdfreader.pdf.viewer.document.signer", "photo.manager.private.photogallery", "mic.app.gastosdiarios", "ru.uxapps.counter", "com.dragonpuzzle.rescue", "com.oceanmtech.dmt", "com.miniit.spotit", "app.melon.icompass", "com.miniclip.cricketleague", "com.rioo.runnersubway", "con.hotspot.vpn.free.master", "animal.connect.relax.match.puzzle", "com.matteljv.uno", "english.hindi.translator.translate.translation", "com.criclineguru.criclinegurupro", "com.dencreak.dlcalculator", "com.aadhan.hixic", "media.audioplayer.musicplayer", "com.sweetedge.japacounter", "com.kaigalmane.puccertificate", "com.voicechanger.audioeffect.editor.funnyvoice", "com.dailymail.online", "aistudio.pdfreader.pdfviewer.pdfscanner", "com.oplus.phonemanager", "com.fanzetech.holyquran", "com.madfatcat.bomber", "com.amapps.media.music", "com.vinod.sarkarinaukri", "com.bhaktiappsstore.shivaringtonesangrah", "com.readpdf.pdfreader.pdfviewer", "com.compass.digital.direction.directionfinder", "game.bubble.shooter.dragon.pop", "com.phongphan.miracast", "badminton.king.sportsgame.smash", "com.gym.racegame", "com.taycoongames.bullfighter.offline.game", "vh.one", "com.nexstreaming.app.kinemasterfree", "com.first75.voicerecorder2", "com.network18.cnbctv18", "com.real.truck.drive.transport", "com.spcomes.emerge", "com.saranyu.shemarooworld", "com.liveradio.fmradio.radiotuner.radiostation.amradio", "com.translation.englishtohinditranslator", "com.dam.builder", "com.miniclip.drone1", "free_translator.hien", "incomeexpense.incomeexpense", "com.navigator.delhimetroapp", "com.ace.ex.file.manager", "com.email.emailloginallemailconnect", "com.ig.color.car.coloring", "com.nokoprint", "com.plarium.mechlegion", "com.mathbrain.sudoku", "line.color.adventure", "com.avp.filereader.pdfreader.pdfviewer", "com.bloodsugar.bloodpressure.bloodsugartracking", "com.kayac.rungun", "net.fast.web.browser", "pdfreader.pdfviewer.allofficedocumentreader.pdfgo", "com.yablio.sendfilestotv", "gin.rummy.plus.free.online.offline.classic.card.game", "com.ea.gp.fifamobile", "com.pikabox.drivespace", "sachin.cricket.game", "org.player", "com.opera.browser", "com.progoti.tallykhata", "blockpuzzle.wood.legend.jewel", "com.camerasideas.instashot", "com.storymatrix.drama", "com.dewmobile.kuaiya.play", "com.alignit.ludo", "at.ner.SolitaireSpider", "diy.makeup.artist.jogo.maquiagem.maquillaje.makyaj.oyunu", "com.appforstudent.ncertchemistrysolutionclass11th", "com.aichatbot.mateai", "offroad.racing.game", "com.haugland.woa", "com.neuralplay.android.bridge", "com.mxxtech.hdcamera", "com.qrcode.barcode.scanner.newqr", "com.pdfreader.free.viewer.documentreader", "com.save.princess.girl.dragon.out.and", "solitaire.patience.card.games.klondike.free", "com.olx.pk", "com.a1.xlsx.reader.spread.sheets.viewer.xls.files.sheet.editor.converter", "com.earwax.clinic.game", "com.weather.Weather", "com.miniclip.plagueinc", "com.gpsmapcamera.phototimestamp.datestamper.gpscamera.photodatestamp.geotagapp", "jp.co.conduits.calcbas", "com.himalayaapps.tataskyremote", "com.download.whatstatus", "com.easybrain.sudoku.android"};
    private final Object mGetStreamVolumeLock = new Object();
    private int mStreamVolumeIndex = -1;
    private long mPreTimeMills = 0;
    private String mPrePackageName = "";
    private int mStreamMusicMaxVolume = 0;
    private int mAppStreamMusicMaxVolRangeOnSystemSide = 0;
    private int mAppSteplessVolCompatibleHash = 0;
    private boolean mSteplessVolumeSupport = false;
    private boolean mSteplessVolumeSupportInit = false;
    private boolean mAppSteplessVolCompatible = false;

    public AudioManagerExtImpl() {
        this.mOplusMultiAppVolumeAdjustSupported = false;
        this.mOplusGameRunBackgroundSupported = false;
        if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.multi_app.volume.adjust.support")) {
            this.mOplusMultiAppVolumeAdjustSupported = true;
        }
        if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.game.run.background.support")) {
            this.mOplusGameRunBackgroundSupported = true;
        }
    }

    public static AudioManagerExtImpl getInstance(Object obj) {
        AudioManagerExtImpl audioManagerExtImpl;
        synchronized (AudioManagerExtImpl.class) {
            if (sInstance == null) {
                sInstance = new AudioManagerExtImpl();
            }
            audioManagerExtImpl = sInstance;
        }
        return audioManagerExtImpl;
    }

    private static IAudioService getService() {
        if (sService != null) {
            return sService;
        }
        IBinder b = ServiceManager.getService(OplusResolverIntentUtil.DEFAULT_APP_AUDIO);
        sService = IAudioService.Stub.asInterface(b);
        return sService;
    }

    public boolean getDebugLog() {
        mDebugLog = SystemProperties.getBoolean("persist.sys.assert.panic", false);
        return mDebugLog;
    }

    public void setLogOn() {
        Log.d(TAG, "setDebugLogOn +++");
        setParametersForCommonExtends("OPLUS_AUDIO_SET_DEBUG_LOG=on");
        if (Build.isQcomPlatform()) {
            setQcomDump(true);
        } else if (Build.isMtkPlatform()) {
            setMtkDump(true);
        }
    }

    public void setLogOff() {
        Log.d(TAG, "setDebugLogOff +++");
        setParametersForCommonExtends("OPLUS_AUDIO_SET_DEBUG_LOG=off");
        if (Build.isQcomPlatform()) {
            setQcomDump(false);
        } else if (Build.isMtkPlatform()) {
            setMtkDump(false);
        }
    }

    public void setLogDump() {
        Log.d(TAG, "setDebugLogDump +++");
    }

    public void setMtkDump(boolean on) {
        if (on) {
            AudioSystem.setParameters("vendor.af.mixer.pcm=1");
            AudioSystem.setParameters("vendor.af.track.pcm=1");
            AudioSystem.setParameters("vendor.af.offload.write.raw=1");
            AudioSystem.setParameters("vendor.af.resampler.pcm=1");
            AudioSystem.setParameters("vendor.af.mixer.end.pcm=1");
            AudioSystem.setParameters("vendor.af.record.dump.pcm=1");
            AudioSystem.setParameters("vendor.af.effect.pcm=1");
            AudioSystem.setParameters("vendor.af.mixer.drc.pcm=1");
            AudioSystem.setParameters("vendor.aaudio.pcm=1");
            return;
        }
        AudioSystem.setParameters("vendor.af.mixer.pcm=0");
        AudioSystem.setParameters("vendor.af.track.pcm=0");
        AudioSystem.setParameters("vendor.af.offload.write.raw=0");
        AudioSystem.setParameters("vendor.af.resampler.pcm=0");
        AudioSystem.setParameters("vendor.af.mixer.end.pcm=0");
        AudioSystem.setParameters("vendor.af.record.dump.pcm=0");
        AudioSystem.setParameters("vendor.af.effect.pcm=0");
        AudioSystem.setParameters("vendor.af.mixer.drc.pcm=0");
        AudioSystem.setParameters("vendor.aaudio.pcm=0");
    }

    public void setQcomDump(boolean on) {
        if (on) {
            AudioSystem.setParameters("pcm_dump=2047");
        } else {
            AudioSystem.setParameters("pcm_dump=0");
        }
    }

    public boolean adjustStreamVolumePermission(Context context, int streamType, int direction) {
        IAudioService service = getService();
        if (streamType == 3) {
            try {
                if (!canSetStreamVolumeFromAudioServer()) {
                    String result = OplusAtlasManager.getInstance().getAttributeByAppName(CONTROL_MODULE_NAME, CONTROL_PACKAGE_NAME);
                    if (result != null && result.equalsIgnoreCase("true") && !OplusAtlasManager.getInstance().interfaceCallPermissionCheck(AJSP_INTERFACE_NAME, context.getOpPackageName())) {
                        Log.d(TAG, context.getOpPackageName() + " do not have adjustStreamVolume permission.");
                        return false;
                    }
                    boolean disableMute = SystemProperties.getBoolean("ro.config.disable_mute", false);
                    if (!disableMute || streamType != 3 || ((direction != -100 && direction != 100) || !service.isMusicActive(false) || OplusAtlasManager.getInstance().interfaceCallPermissionCheck("adjustStreamVolumeMute", context.getOpPackageName()))) {
                        return true;
                    }
                    Log.d(TAG, context.getOpPackageName() + " can not set STREAM_MUSIC mute.");
                    return false;
                }
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        return true;
    }

    private int oplusCheckApsAndGetStreamVolume(int streamType) {
        int index = AudioSystem.DEFAULT_STREAM_VOLUME[streamType];
        try {
            if (AudioSystem.checkAudioPolicyService() == 0 && AudioSystem.checkAudioFlinger() == 0) {
                int index2 = getService().getStreamVolume(streamType);
                return index2;
            }
            Log.d(TAG, "check_AudioPolicyService = false");
            return index;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int oplusGetStreamVolume(Context context, int streamType) {
        String packageName = context.getOpPackageName();
        if (Arrays.asList(LimitGetStreamVolumePackageName).contains(packageName) && streamType == 3) {
            synchronized (this.mGetStreamVolumeLock) {
                if (isGetStreamVolumeFrequently(packageName)) {
                    int index = getStreamVolumeInDaemon();
                    Log.d(TAG, "getStreamVolume too fast, volume index=" + index + ", package=" + packageName);
                    return index;
                }
                int index2 = oplusCheckApsAndGetStreamVolume(streamType);
                setStreamVolumeInDaemon(index2, packageName);
                Log.d(TAG, "getStreamVolume normal, volume index=" + index2);
                return index2;
            }
        }
        int index3 = oplusCheckApsAndGetStreamVolume(streamType);
        Log.d(TAG, "getStreamVolume packageName=" + packageName + ", index=" + index3 + ", streamType=" + streamType);
        return getSteplessVolCompliantIndex(streamType, index3, true, packageName);
    }

    public int oplusGetStreamMaxVolume(Context context, int streamType) {
        IAudioService service = getService();
        String packageName = context.getOpPackageName();
        if (streamType == 3) {
            try {
                if (Process.myUid() > 10000) {
                    if (isSteplessVolumeFeatureSupportOnDevice(packageName) && !this.mAppSteplessVolCompatible) {
                        int maxVolume = this.mAppStreamMusicMaxVolRangeOnSystemSide / 10;
                        return maxVolume;
                    }
                    int maxVolume2 = this.mAppStreamMusicMaxVolRangeOnSystemSide;
                    return maxVolume2;
                }
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        return service.getStreamMaxVolume(streamType);
    }

    public boolean setRingerModePermission(Context context, int ringerMode) {
        if (ringerMode == 0 && !OplusAtlasManager.getInstance().interfaceCallPermissionCheck("setRingerModePermission", context.getOpPackageName())) {
            Log.d(TAG, context.getOpPackageName() + "do not setRingerModePermission to RINGER_MODE_SILENT");
            return false;
        }
        return true;
    }

    private boolean canSetStreamVolumeFromAudioServer() {
        IAudioService service = getService();
        try {
            return service.setStreamVolumePermission();
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean setStreamVolumePermission(Context context, int streamType) {
        String result;
        if (streamType == 3) {
            context.getOpPackageName();
            if (!canSetStreamVolumeFromAudioServer() && (result = OplusAtlasManager.getInstance().getAttributeByAppName(CONTROL_MODULE_NAME, "setStreamVolume")) != null && result.equalsIgnoreCase("true") && !OplusAtlasManager.getInstance().interfaceCallPermissionCheck("setStreamVolumePermission", context.getOpPackageName())) {
                Log.d(TAG, context.getOpPackageName() + " do not have setStreamVolume Permission ");
                return false;
            }
        }
        return true;
    }

    public boolean setSpeakerphoneOnPermission() {
        return true;
    }

    public boolean setBluetoothScoOnPermission() {
        return true;
    }

    public boolean setMicrophoneMutePermission(Context context) {
        String result = OplusAtlasManager.getInstance().getAttributeByAppName(CONTROL_MODULE_NAME, "setMicrophoneMute");
        if (result != null && result.equalsIgnoreCase("true") && !OplusAtlasManager.getInstance().interfaceCallPermissionCheck("setMicrophoneMutePermission", context.getOpPackageName())) {
            Log.d(TAG, context.getOpPackageName() + " do not setMicrophoneMute in call");
            return false;
        }
        return true;
    }

    public boolean setMuteUidVolumePermission(Context context, String keyValuePairs) {
        String value;
        String state = OplusAtlasManager.getInstance().getAttributeByAppName(CONTROL_MODULE_NAME, "muteUidVolume");
        if (state != null && state.equalsIgnoreCase("true") && (value = OplusAtlasManager.getInstance().getAttributeByAppName("oplus-muteStreamVolume", context.getOpPackageName())) != null && value.equals("true")) {
            Log.d(TAG, "setParameters: " + keyValuePairs + " PackageName: " + context.getOpPackageName());
            reportSetMuteStreamInfo(context, keyValuePairs);
            return true;
        }
        return false;
    }

    private void reportSetMuteStreamInfo(Context context, String keyValuePairs) {
        StringBuilder mutedpackageNames = new StringBuilder();
        String callingPackageName = context.getOpPackageName();
        if (TextUtils.isEmpty(keyValuePairs)) {
            return;
        }
        if (keyValuePairs.split("=").length <= 1) {
            Log.e(TAG, "reportSetMuteStreamInfo: keyValuePairs.split error, length <= 1.");
            return;
        }
        String oplusMuteStreamInfoStr = keyValuePairs.split("=")[1];
        if (TextUtils.isEmpty(oplusMuteStreamInfoStr)) {
            Log.e(TAG, "reportSetMuteStreamInfo: oplusMuteStreamInfoStr is null!!");
            return;
        }
        String[] oplusMuteStreamInfoArr = oplusMuteStreamInfoStr.split(":");
        if (oplusMuteStreamInfoArr == null || oplusMuteStreamInfoArr.length <= 1) {
            Log.e(TAG, "reportSetMuteStreamInfo: oplusMuteStreamInfoArr has no pid|uid infos!");
            return;
        }
        try {
            int muteType = Integer.parseInt(oplusMuteStreamInfoArr[0]);
            for (int i = 1; i < oplusMuteStreamInfoArr.length; i++) {
                String mutePidUidStr = oplusMuteStreamInfoArr[i];
                String[] mutePidUid = mutePidUidStr.split("\\|");
                if (mutePidUid.length <= 1) {
                    Log.d(TAG, "reportSetMuteStreamInfo: mutePidUid.length < 1 !");
                    return;
                }
                try {
                    int uid = Integer.parseInt(mutePidUid[1]);
                    String mutedPackageName = context.getPackageManager().getNameForUid(uid);
                    if (!TextUtils.isEmpty(mutedPackageName)) {
                        mutedpackageNames.append(mutedPackageName);
                        mutedpackageNames.append(" ");
                    }
                } catch (NumberFormatException e) {
                    Log.e(TAG, "reportSetMuteStreamInfo: uid error, mutePidUidStr value: " + mutePidUidStr);
                    return;
                }
            }
            String reportData = "MM_FB_EventID#10015#PackageName#" + mutedpackageNames.toString() + "#CallingPackageName#" + callingPackageName + "#MuteType#" + muteType;
            OplusAtlasManager.getInstance().setEvent(OplusAtlasEventDefine.ATLAS_EVENT_ATLASSERVICE_FEEDBACK, reportData);
            Log.d(TAG, "reportSetMuteStreamInfo: reportData = " + reportData);
        } catch (NumberFormatException e2) {
            Log.e(TAG, "reportSetMuteStreamInfo muteType invalid, error value: " + oplusMuteStreamInfoArr[0]);
        }
    }

    public boolean setCustomApiParametersPermission(Context context, String keyValuePairs) {
        String value;
        String state = OplusAtlasManager.getInstance().getAttributeByAppName(CONTROL_MODULE_NAME, "customApiParamSet");
        if (state == null || !state.equalsIgnoreCase("true") || (value = OplusAtlasManager.getInstance().getAttributeByAppName("customApi-setParameters", context.getOpPackageName())) == null || !value.equals("true")) {
            return false;
        }
        Log.d(TAG, "setParameters: " + keyValuePairs + " PackageName: " + context.getOpPackageName());
        return true;
    }

    public void setUnderWaterMutePermission(Context context, String keyValuePairs) {
        if (ATLAS_PACKAGE_NAME.equals(context.getOpPackageName()) || CUSTOMIZE_COREAPP_PACKAGE_NAME.equals(context.getOpPackageName()) || setCustomApiParametersPermission(context, keyValuePairs)) {
            String pkgName = context.getOpPackageName();
            IAudioService service = getService();
            try {
                service.setParameters(keyValuePairs + ":" + pkgName);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    }

    public boolean setParametersPermission(Context context, String keyValuePairs) {
        if (keyValuePairs.startsWith("oplusMuteStream")) {
            return setMuteUidVolumePermission(context, keyValuePairs);
        }
        if (Binder.getCallingUid() >= 10000 && keyValuePairs.startsWith(PARAMETER_SUPER_VOLUME)) {
            Log.e(TAG, "apps that don't have permission set super volume, uid=" + Binder.getCallingUid() + ", pid=" + Binder.getCallingPid());
            return false;
        }
        if (keyValuePairs.startsWith("OPLUS_AUDIORUS_") && !ATLAS_PACKAGE_NAME.equals(context.getOpPackageName())) {
            Log.e(TAG, "this parameter key can only be set by com.oplus.atlas");
            return false;
        }
        if (keyValuePairs.startsWith("super_power_satellite") && !ATLAS_PACKAGE_NAME.equals(context.getOpPackageName())) {
            Log.e(TAG, "this super_power_satellite_state parameter key can only be set by com.oplus.atlas");
            return false;
        }
        if (isCustomApiParameters(keyValuePairs)) {
            if (!keyValuePairs.startsWith(SPEAKER_MUTE_CMD)) {
                return CUSTOMIZE_COREAPP_PACKAGE_NAME.equals(context.getOpPackageName()) || setCustomApiParametersPermission(context, keyValuePairs);
            }
            setUnderWaterMutePermission(context, keyValuePairs);
            return false;
        }
        if (keyValuePairs.startsWith(IN_CALL_MUSIC_SESSION_KEY)) {
            return VDC_SERVICE_PACKAGE_NAME.equals(context.getOpPackageName()) || SPEECHASSIST_PACKAGE_NAME.equals(context.getOpPackageName()) || "com.android.incallui".equals(context.getOpPackageName());
        }
        if (keyValuePairs.startsWith(OPLUS_SET_TRACKVOLUME)) {
            boolean hasTrackVolumePermission = OPLUS_GAMES_PACKAGE_NAME.equals(context.getOpPackageName());
            if (this.mOplusMultiAppVolumeAdjustSupported) {
                hasTrackVolumePermission = hasTrackVolumePermission || "com.android.systemui".equals(context.getOpPackageName());
            }
            if (this.mOplusGameRunBackgroundSupported) {
                return hasTrackVolumePermission || "com.oplus.exsystemservice".equals(context.getOpPackageName());
            }
            return hasTrackVolumePermission;
        }
        if (keyValuePairs.startsWith(AUDIO_PARAMETER_KEY_OPLUS_SET_VC_DOWNLINK_MUTE)) {
            return VDC_SERVICE_PACKAGE_NAME.equals(context.getOpPackageName());
        }
        if (keyValuePairs.startsWith(AUDIO_PARAMETER_KEY_OPLUS_OCAR_MODE)) {
            return VDC_SERVICE_PACKAGE_NAME.equals(context.getOpPackageName());
        }
        if (keyValuePairs.startsWith(AUDIO_PARAMETER_KEY_OPLUS_TRANSFER_MODE)) {
            return OCAR_SERVICE_PACKAGE_NAME.equals(context.getOpPackageName()) || VDC_SERVICE_PACKAGE_NAME.equals(context.getOpPackageName());
        }
        if (keyValuePairs.startsWith(PLAYBACK_CAPTURE_UID)) {
            return OPLUS_CAST_PACKAGE_NAME.equals(context.getOpPackageName()) || (getDebugLog() && Binder.getCallingUid() < 10000);
        }
        if (keyValuePairs.startsWith(UPDATE_VOICE_CALL_NC_STATE)) {
            return false;
        }
        if (keyValuePairs.startsWith(KEY_OPLUS_EXAUDIOFOCUS_ENABLE)) {
            return VDC_SERVICE_PACKAGE_NAME.equals(context.getOpPackageName());
        }
        if (Binder.getCallingUid() >= 10000 && keyValuePairs.startsWith(KEY_AOSP_ROTATION)) {
            Log.e(TAG, "only system app have permission set rotation, uid=" + Binder.getCallingUid() + ", pid=" + Binder.getCallingPid());
            return false;
        }
        if (Binder.getCallingUid() >= 10000 && keyValuePairs.startsWith(UPDATE_APPVOLUME_TO_AUDIOSERVER)) {
            Log.e(TAG, "only system app have permission update app volumemap, uid=" + Binder.getCallingUid());
            return false;
        }
        if (!keyValuePairs.startsWith(GAME_MODE_SWITCH) || ATLAS_PACKAGE_NAME.equals(context.getOpPackageName())) {
            return true;
        }
        Log.e(TAG, "only atlas has permission to update game mode switch, uid=" + Binder.getCallingUid());
        return false;
    }

    public boolean setParametersForCommonExtends(String keyValuePairs) {
        if (keyValuePairs.startsWith("OPLUS_AUDIO_SET_") || keyValuePairs.startsWith("DualHeadPh")) {
            IAudioService service = getService();
            try {
                service.setParameters(keyValuePairs);
                return true;
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        if (keyValuePairs.startsWith("binaural_recording_switch")) {
            IAudioService service2 = getService();
            try {
                service2.cacheBinauralRecordParameters(keyValuePairs);
                return false;
            } catch (RemoteException e2) {
                throw e2.rethrowFromSystemServer();
            }
        }
        if (keyValuePairs.startsWith("OplusLosslessFlag") || keyValuePairs.startsWith(PLAYBACK_CAPTURE_UID)) {
            IAudioService service3 = getService();
            try {
                service3.setParameters(keyValuePairs);
                return false;
            } catch (RemoteException e3) {
                throw e3.rethrowFromSystemServer();
            }
        }
        if (keyValuePairs.startsWith(AUDIO_PARAMETER_KEY_OPLUS_SET_VC_DOWNLINK_MUTE) || keyValuePairs.startsWith(AUDIO_PARAMETER_KEY_OPLUS_TRANSFER_MODE)) {
            IAudioService service4 = getService();
            try {
                service4.setParameters(keyValuePairs);
                return false;
            } catch (RemoteException e4) {
                throw e4.rethrowFromSystemServer();
            }
        }
        if (keyValuePairs.startsWith(KEY_OPLUS_EXAUDIOFOCUS_ENABLE)) {
            IAudioService service5 = getService();
            try {
                service5.setParameters(keyValuePairs);
                return true;
            } catch (RemoteException e5) {
                throw e5.rethrowFromSystemServer();
            }
        }
        if (keyValuePairs.startsWith(UPDATE_APPVOLUME_TO_AUDIOSERVER)) {
            IAudioService service6 = getService();
            try {
                service6.setParameters(keyValuePairs);
                return true;
            } catch (RemoteException e6) {
                throw e6.rethrowFromSystemServer();
            }
        }
        if (keyValuePairs.startsWith(GAME_MODE_SWITCH)) {
            IAudioService service7 = getService();
            try {
                service7.setParameters(keyValuePairs);
                return true;
            } catch (RemoteException e7) {
                throw e7.rethrowFromSystemServer();
            }
        }
        return false;
    }

    public String getParametersForCommonExtends(String keys) {
        IAudioService service = getService();
        try {
            return service.getParameters(keys);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    private boolean isCustomApiParameters(String keyValuePairs) {
        if (keyValuePairs == null || keyValuePairs.length() == 0) {
            return false;
        }
        if (!keyValuePairs.startsWith("record_forbid") && !keyValuePairs.startsWith("oplus_power_analysis_command") && !keyValuePairs.startsWith(SPEAKER_MUTE_CMD)) {
            return false;
        }
        return true;
    }

    private void setStreamVolumeInDaemon(int volume, String currentPackageName) {
        this.mStreamVolumeIndex = volume;
        this.mPrePackageName = currentPackageName;
        this.mPreTimeMills = System.currentTimeMillis();
    }

    private boolean isGetStreamVolumeFrequently(String currentPackageName) {
        long currentTimeMills = System.currentTimeMillis();
        if (!TextUtils.isEmpty(currentPackageName) && currentPackageName.equals(this.mPrePackageName) && currentTimeMills - this.mPreTimeMills < 40) {
            return true;
        }
        return false;
    }

    private int getStreamVolumeInDaemon() {
        return this.mStreamVolumeIndex;
    }

    private boolean isSteplessVolumeFeatureSupportOnDevice(String caller) {
        boolean compatiable;
        try {
            if (!this.mSteplessVolumeSupportInit || this.mAppSteplessVolCompatibleHash != getSteplessVolCompatibleHash()) {
                if (getDebugLog()) {
                    Log.v(TAG, "isSteplessVolumeFeatureSupportOnDevice init " + this.mSteplessVolumeSupportInit + " ,packageName=" + caller + ", ProcessName " + Process.myProcessName());
                }
                this.mStreamMusicMaxVolume = getService().getStreamMaxVolume(3);
                this.mSteplessVolumeSupport = this.mStreamMusicMaxVolume > 100;
                if (Process.myUid() < 10000) {
                    this.mAppSteplessVolCompatible = true;
                    this.mAppStreamMusicMaxVolRangeOnSystemSide = this.mStreamMusicMaxVolume;
                } else {
                    boolean distingwishProcess = !OplusAtlasManager.getInstance().interfaceCallPermissionCheck("appAllProcessSteplessVolumeCompatible", caller);
                    if (distingwishProcess) {
                        compatiable = OplusAtlasManager.getInstance().interfaceCallPermissionCheck("processSteplessVolumeCompatible", Process.myProcessName());
                    } else {
                        compatiable = OplusAtlasManager.getInstance().interfaceCallPermissionCheck("steplessVolumeCompatible", caller);
                    }
                    String value = OplusAtlasManager.getInstance().getAttributeByAppName("oplus-getStreamMaxVolume", caller);
                    if (value != null) {
                        try {
                            this.mAppStreamMusicMaxVolRangeOnSystemSide = Integer.parseInt(value) * 10;
                        } catch (NumberFormatException e) {
                            this.mAppStreamMusicMaxVolRangeOnSystemSide = this.mStreamMusicMaxVolume;
                        }
                    } else {
                        this.mAppStreamMusicMaxVolRangeOnSystemSide = this.mStreamMusicMaxVolume;
                    }
                    if (compatiable && value == null) {
                        this.mAppSteplessVolCompatible = true;
                    }
                    this.mAppSteplessVolCompatible = false;
                }
                this.mAppSteplessVolCompatibleHash = getSteplessVolCompatibleHash();
                this.mSteplessVolumeSupportInit = true;
            }
            return this.mSteplessVolumeSupport;
        } catch (RemoteException e2) {
            throw e2.rethrowFromSystemServer();
        }
    }

    private int getSteplessVolCompatibleHash() {
        return (this.mAppSteplessVolCompatible + "," + this.mAppStreamMusicMaxVolRangeOnSystemSide + "," + Process.myProcessName() + "," + Process.myPid()).hashCode();
    }

    public int getSteplessVolCompliantIndex(int streamType, int inputIndex, boolean downScale, String caller) {
        int outputIndex;
        int outputIndex2 = inputIndex;
        int dstRangeMax = this.mAppStreamMusicMaxVolRangeOnSystemSide;
        if (streamType == 3 && Process.myUid() >= 10000 && isSteplessVolumeFeatureSupportOnDevice(caller) && !this.mAppSteplessVolCompatible) {
            if (downScale) {
                outputIndex = (outputIndex2 + 5) / 10;
                dstRangeMax /= 10;
            } else {
                outputIndex = outputIndex2 * 10;
            }
            if (outputIndex > dstRangeMax) {
                outputIndex2 = dstRangeMax;
            } else if (outputIndex >= 0) {
                outputIndex2 = outputIndex;
            } else {
                outputIndex2 = 0;
            }
            if (getDebugLog()) {
                Log.v(TAG, "steplessVolCompliantIndex packageName=" + caller + ", is not compatible with Stepless Volume," + (downScale ? "down" : "up") + "Scale index to " + outputIndex2 + ", processName: " + Process.myProcessName());
            }
        }
        return outputIndex2;
    }
}
