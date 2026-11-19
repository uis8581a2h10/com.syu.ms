package n0;

import android.R;
import android.content.Intent;
import android.net.ProxyProperties;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemProperties;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import app.App;
import base.Configure;
import chip.Chip;
import com.syu.jni.ToolsJni;
import module.sound.AudioDevice;
import module.sound.C32107;
import module.sound.C3702;
import plugins.ZLink;
import ui.Bar;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class a1 extends d4 {
    public ui.a B;
    public Runnable C = new g();
    public Runnable D = new h();
    public Runnable E = new b();
    public Runnable F = new c();
    public Runnable G = new d();
    public Toast H = null;
    public boolean I = false;
    public Runnable J = new e();
    public final Handler K = new f(Looper.getMainLooper());

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16349a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f16350b;

        public a(int i2) {
            this.f16350b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.e.e() != this.f16350b) {
                l4.i(this);
                return;
            }
            int i2 = this.f16349a + 1;
            this.f16349a = i2;
            if (i2 >= 2) {
                this.f16349a = 0;
                float fP = o1.q0.p();
                u0.d.c0(o1.o0.a((int) fP, 0, 255));
                boolean zR3 = a1.this.R3();
                if (!zR3) {
                    a1 a1Var = a1.this;
                    int[] iArr = a1Var.f16408j;
                    if (fP < iArr[1]) {
                        if (zR3 || fP >= iArr[0]) {
                            return;
                        }
                        a1Var.f3(false);
                        return;
                    }
                }
                a1.this.f3(true);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a1.this.K.sendEmptyMessageDelayed(0, 100L);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o1.m.a().removeCallbacks(this);
            a1.this.X3("Speed up to 120KM/H . Please slow down !");
            a1.this.X3("Attention: " + u0.b.f17320g1 + "KM/H !");
            a1.this.I = true;
            o1.m.a().postDelayed(this, 3000L);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16354a = 0;

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u0.b.f17320g1 = a.i.k("ro.fyt.speed_max", u0.b.f17320g1);
            boolean z2 = false;
            if (u0.b.a2 <= u0.b.f17320g1) {
                o1.m.a().removeCallbacks(a1.this.F);
                a1.this.I = false;
            } else if (!a1.this.I) {
                o1.m.a().removeCallbacks(a1.this.F);
                o1.m.a().post(a1.this.F);
            }
            if (u0.b.f17336m != 0 || this.f16354a == u0.b.a2) {
                return;
            }
            boolean zL = o1.s0.l("persist.fyt.disable_video", true);
            int i2 = u0.b.a2;
            this.f16354a = i2;
            if (zL && i2 > 20) {
                z2 = true;
            }
            a.f.p().t(LogType.ZLINK, "20km/h == DataMain.sHandbrakeEnable == " + u0.b.f17336m + " DataMain.sHandbrake == " + u0.b.f17330k + " hideVideo : " + z2);
            a.i.Z("sys.lsec_hidevideo", z2 ? "1" : "0");
            App.c().sendBroadcast(new Intent("com.lsec.hidevideo"));
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a1 a1Var = a1.this;
            a1Var.I = false;
            a1Var.K.sendEmptyMessageDelayed(0, 500L);
        }
    }

    public class f extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16357a;

        public f(Looper looper) {
            super(looper);
            this.f16357a = 0;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            u0.b.f17320g1 = a.i.k("ro.fyt.speed_max", u0.b.f17320g1);
            if (u0.b.a2 > u0.b.f17320g1) {
                a1 a1Var = a1.this;
                if (!a1Var.I) {
                    a1Var.X3("Speed up to 120KM/H . Please slow down !");
                    a1.this.X3("Attention: " + u0.b.f17320g1 + "KM/H !");
                    a1.this.I = true;
                    o1.m.a().removeCallbacks(a1.this.J);
                }
            }
            o1.m.a().removeCallbacks(a1.this.J);
            o1.m.a().postDelayed(a1.this.J, 3000L);
            if (u0.b.f17336m != 0 || this.f16357a == u0.b.a2) {
                return;
            }
            boolean zL = o1.s0.l("persist.fyt.disable_video", true);
            int i2 = u0.b.a2;
            this.f16357a = i2;
            boolean z2 = zL && i2 > 20;
            a.f.p().t(LogType.ZLINK, "20km/h == DataMain.sHandbrakeEnable == " + u0.b.f17336m + " DataMain.sHandbrake == " + u0.b.f17330k + " hideVideo : " + z2);
            a.i.Z("sys.lsec_hidevideo", z2 ? "1" : "0");
            App.c().sendBroadcast(new Intent("com.lsec.hidevideo"));
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ui.a aVar = a1.this.B;
            if (aVar != null) {
                aVar.s(y0.f.f18032c, y0.f.f18050i == 1);
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o1.m.a().post(a1.this.C);
        }
    }

    public class i implements Bar.a {
        public i() {
        }

        @Override // ui.Bar.a
        public void a(int i2, boolean z2) {
        }

        @Override // ui.Bar.a
        public void b() {
            a1.this.B.o();
        }

        @Override // ui.Bar.a
        public void c() {
            y0.h.u0(-2);
        }

        @Override // ui.Bar.a
        public void d() {
            y0.h.u0(-1);
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            y0.h.u0(-5);
        }
    }

    public class k implements ui.a.f {
        public k() {
        }

        @Override // ui.a.f
        public void a(boolean z2) {
            if (z2) {
                y0.g.f18089d.a(a1.this.D, 1);
                y0.g.f18090e.a(a1.this.D, 1);
            }
        }
    }

    public class l implements o1.o {
        public l() {
        }

        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 != -3) {
                return true;
            }
            int[] iArr2 = u0.b.f17361w == 0 ? u0.b.Y2 : u0.b.Z2;
            int length = iArr2 == null ? 0 : iArr2.length;
            if (length == 0) {
                return true;
            }
            if (u0.b.f17327j == 1 && iArr2[0] == 0) {
                u0.d.N(0);
                return true;
            }
            int iA = o1.o0.a(iArr2[((o1.n0.c(iArr2, u0.b.K) + length) - 1) % length], 0, u0.b.Q);
            if (iA == 0) {
                u0.d.N(1);
                a.i.a0(200L);
                u0.d.V(o1.o0.a(iArr2[length - 1], 0, u0.b.Q));
            } else {
                u0.d.V(iA);
            }
            return true;
        }
    }

    public class m implements o1.p {
        public m() {
        }

        @Override // o1.p
        public void d(Object obj) {
            if (obj == null) {
                return;
            }
            ToolsJni.cmd_251_Normal_Io_Set(0, ((Integer) obj).intValue() == 6 ? 1 : 0);
        }
    }

    public class n implements c.g.a {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                u0.d.I3(60, 7);
            }
        }

        public n() {
        }

        @Override // c.g.a
        public boolean a() {
            if (!o1.u.S(a.b.f23k)) {
                o1.u.f(a.b.f24l);
            }
            o1.l.a().postDelayed(new a(), 500L);
            return true;
        }
    }

    public class o implements c.g.a {
        public o() {
        }

        @Override // c.g.a
        public boolean a() {
            if (o1.u.S(a.b.f23k)) {
                u0.d.I3(60, 8);
            } else {
                c.f.e().c(5);
            }
            return true;
        }
    }

    @Override // n0.d4
    public void C3() {
        super.C3();
        o1.h.f16861b.d(this.E);
    }

    @Override // n0.d4
    public void H3(AudioDevice audioDevice) {
        super.H3(audioDevice);
        String strO = o1.s0.o("sys.fyt.bluetooth_type", "0");
        if (!(audioDevice instanceof C32107)) {
            if (audioDevice instanceof C3702) {
                ((C3702) audioDevice).I1(C3702.f15428a1, 124);
                return;
            }
            return;
        }
        audioDevice.L0(6, C32107.CHANNEL.AUX.f15227a);
        if (strO.equals("2") || strO.equals("4") || strO.equals("6")) {
            C32107.CHANNEL channel = C32107.CHANNEL.TV;
            audioDevice.L0(2, channel.f15227a);
            audioDevice.L0(3, channel.f15227a);
        }
        audioDevice.M0(138, 2);
    }

    @Override // n0.d4
    public void I3(e1.c cVar) {
        super.I3(cVar);
    }

    @Override // n0.d4
    public void M2() throws Throwable {
        super.M2();
        o1.u.Q0();
        ZLink.Y().h0("ACTION_ENTER");
    }

    @Override // n0.d4
    public void P2() {
        if (g.e.e() != 6) {
            z.a.f18168w.a("/dev/snd/sound_spectrogram");
            z.k.c();
            u0.b.w4[7] = 22;
        } else {
            u0.b.w4[3] = 6;
            y0.d.r();
            y0.d.x();
            z.k.g("/dev/ttyS0");
        }
    }

    @Override // n0.d4
    public boolean R3() {
        return u0.b.f17315f == 1 && y0.f.C0 >= 30;
    }

    @Override // n0.d4
    public void S2() throws Throwable {
        g.g gVar = g.e.f2290a;
        if (gVar != null && (gVar instanceof g.j)) {
            ((g.j) gVar).b0(1);
            try {
                int i2 = SystemProperties.getInt("persist.lsec7731.DVRHdPort", 0);
                String[] strArrSplit = SystemProperties.get("ro.lsec7731.UsbHdPort", "0,0").split(",");
                if ((i2 + ProxyProperties.LOCAL_EXCL_LIST).equals(strArrSplit[0])) {
                    ToolsJni.setUsbIndex(0, Integer.valueOf(strArrSplit[1]).intValue());
                } else {
                    if ((i2 + ProxyProperties.LOCAL_EXCL_LIST).equals(strArrSplit[1])) {
                        ToolsJni.setUsbIndex(0, Integer.valueOf(strArrSplit[0]).intValue());
                    }
                }
            } catch (Exception unused) {
            }
        }
        super.S2();
        y0.f.H0 = 100.0f;
        y0.f.I0 = 95.0f;
        y0.f.G0 = 18;
        o1.v vVar = e.c.H;
        vVar.b();
        vVar.a(e.a.h(), -500);
        vVar.a(e.a.j(), 2000);
        W3();
    }

    @Override // n0.d4
    public void U2() throws Throwable {
        g.g gVar = g.e.f2290a;
        if (gVar != null && (gVar instanceof Chip)) {
            ((Chip) gVar).S(!g.e.j(52));
        }
        super.U2();
    }

    public final void W3() {
        l4.a(new a(g.e.e()));
    }

    @Override // n0.d4
    public void X2() throws Throwable {
        b.b.f().b("3", true);
        b.b.f().b("4", true);
        int[] iArr = u0.b.k3;
        int i2 = 4;
        iArr[4] = -1;
        iArr[5] = -1;
        iArr[6] = -1;
        iArr[7] = -1;
        iArr[10] = -1;
        iArr[11] = -1;
        iArr[12] = -1;
        iArr[13] = -1;
        iArr[14] = -1;
        c.h hVarG = c.h.g(App.c());
        hVarG.k(true);
        hVarG.b();
        String str = a.b.f22j;
        boolean zQ = o1.u.Q();
        if (zQ) {
            hVarG.a(new c.h.b(0, 1, str, a.b.f28p));
        } else {
            hVarG.a(new c.h.b(0, 1, a.b.f27o, a.b.f28p));
        }
        hVarG.a(new c.h.b(1, null, a.b.f23k, a.b.f24l));
        if (zQ) {
            hVarG.a(new c.h.b(2, 3, str, "com.syu.btav"));
            hVarG.a(new c.h.b(3, 8, str, a.b.f38z));
        } else {
            hVarG.a(new c.h.b(2, 3, a.b.f23k, "com.syu.bt.act.ActBtAvStart", a.b.f24l));
            hVarG.a(new c.h.b(3, 8, a.b.f37y, a.b.f38z));
        }
        if (!SystemProperties.getBoolean("sys.syu.mode_ignore_video", true)) {
            hVarG.a(new c.h.b(4, 9, a.b.A, a.b.B));
            i2 = 5;
        }
        hVarG.a(new c.h.b(Integer.valueOf(i2), null, "Navi", "Navi"));
        o1.s0.o("sys.fyt.bluetooth_type", "0");
        if (o1.s0.j(SystemProperties.get("persist.sys.syu.audio", "defult"), "32107")) {
            u0.c.f17370b.a(new m());
            ToolsJni.cmd_251_Normal_Io_Set(0, u0.b.D != 6 ? 0 : 1);
        }
        super.X2();
        o1.v vVar = e.c.H;
        vVar.b();
        if (o1.q0.v()) {
            vVar.a(e.a.j(), -500);
            vVar.a(e.a.f(), 2000);
        } else {
            vVar.a(e.a.h(), -500);
            vVar.a(e.a.j(), 2000);
        }
        if (!o1.s0.l("persist.syu.universal_voice", false)) {
            c.g.b().h(7, new n());
        }
        c.g.b().h(8, new o());
    }

    public final void X3(String str) {
        Toast toast = this.H;
        if (toast == null) {
            Toast toastMakeText = Toast.makeText(App.c(), str, 1);
            this.H = toastMakeText;
            TextView textView = (TextView) this.H.getView().findViewById(R.id.message);
            textView.setTextColor(-65536);
            textView.setTextSize(30.0f);
            this.H.setGravity(48, 0, 150);
        } else {
            toast.setText(str);
        }
        Toast toast2 = this.H;
        if (toast2 != null) {
            toast2.show();
        }
    }

    @Override // n0.d4
    public void Z2() {
        g.f.j();
        W3();
        if (g.e.g() == 2) {
            y0.d.f18011b[14] = 6;
        }
    }

    @Override // n0.d4
    public void a3() {
        g.f.k();
        W3();
        u0.b.w4[5] = 2;
    }

    @Override // n0.d4
    public void b3() {
        g.f.l();
        W3();
        if (g.e.g() != 1) {
            if (g.e.g() == 2) {
                u0.b.w4[5] = 2;
                y0.d.f18010a[14] = 5;
                y0.d.f18011b[14] = 6;
                y0.d.f18012c[14] = 2;
                return;
            }
            return;
        }
        g.e.e();
        int[] iArr = u0.b.w4;
        iArr[7] = 22;
        iArr[5] = 2;
        z.k.f("/dev/ttyS1");
        iArr[3] = 3;
        int[] iArr2 = y0.b.f17947b;
        iArr2[4] = iArr2[7];
    }

    @Override // n0.d4
    public int h3() {
        if (this.f16404f == 7 || g.e.j(52)) {
            return 2;
        }
        int i2 = this.f16404f;
        return (i2 == 9 || i2 == 13) ? 12 : -1;
    }

    @Override // n0.d4
    public void j3() {
        Configure.Property.HAND_BREAK_CTL_THIRD_VIDEO.g("true");
        k4.f16509c = "ZHAN";
        m1.a.f13559d = 83;
        u0.b.c2 = 20;
        u0.b.t2 = 1000;
        AudioDevice.E0 = 2;
        super.j3();
        o1.h.f16861b.a(this.E, 0);
        h0.c.f2501i0 = 1;
        h0.c.f2503j0 = 3;
        w0.d.S = 1;
        w0.d.R = 0;
        if (!o1.q0.v()) {
            int iW = a.f.w();
            int i2 = 1024;
            if (iW <= 900) {
                i2 = 800;
            } else if (iW > 1024) {
                i2 = 1280;
            }
            ui.a aVarA = new ui.a.d().p("ui/vol/zhan/").h(80).u(0).l("unmute.png").g("mute.png").c(i2 + "/bar.png").d(i2 + "/bar_p.png").b(i2 + "/bk.png").k("node.png").r("VOL ").o(y0.f.f18044g).i(true).t(28).m(new j()).n(new i()).a();
            this.B = aVarA;
            aVarA.r(6);
            this.B.q(new k());
            a.f.D(this.B);
        }
        u0.b.k2 = true;
    }

    @Override // n0.d4
    public void x3() throws Throwable {
        super.x3();
        int[] iArrE = o1.s0.E(o1.s0.o("ro.syu.brightLevelOfDay", ProxyProperties.LOCAL_EXCL_LIST));
        int[] iArrE2 = o1.s0.E(o1.s0.o("ro.syu.brightLevelOfNight", ProxyProperties.LOCAL_EXCL_LIST));
        u0.b.Y2 = o1.s0.h(iArrE, 2) ? iArrE : new int[]{10, 50, 100};
        if (!o1.s0.h(iArrE, 2)) {
            iArrE2 = new int[]{25, 75, 100};
        }
        u0.b.Z2 = iArrE2;
        h1.a.d().f2559h = 2;
        g.e.a();
        u0.b.b3 = new l();
    }
}
