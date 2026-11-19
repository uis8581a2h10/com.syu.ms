package n0;

import android.bluetooth.BluetoothClass;
import android.net.ProxyProperties;
import android.util.SparseIntArray;
import android.view.View;
import app.App;
import com.syu.jni.ToolsJni;
import module.sound.AudioDevice;
import module.sound.C32107;
import module.sound.C7729;
import ui.Bar;

/* JADX INFO: loaded from: classes2.dex */
public class y2 extends n0.a {
    public static final int[] M = {96, 90, 76, 68, 61, 56, 53, 50, 47, 45, 43, 41, 40, 39, 38, 37, 36, 35, 34, 33, 32, 31, 30, 29, 28, 27, 26, 25, 24, 23, 22, 21, 20, 19, 18, 17, 16};
    public ui.a C;
    public ui.a D;
    public boolean E = false;
    public Runnable F = new j();
    public Runnable G = new k();
    public Runnable H = new l();
    public Runnable I = new m();
    public final Runnable J = new n();
    public Runnable K = new o();
    public final Runnable L = new i();

    public class a extends c.e {
        public a() {
        }

        @Override // c.e
        public boolean e(int i2) {
            if (!o1.u.l0("com.synmoon.carkit")) {
                return false;
            }
            o1.u.H0("com.synmoon.carkit", "com.synmoon.carkit.activity.MainActivity");
            return true;
        }

        @Override // c.e
        public boolean f(int i2, int i3) {
            return false;
        }
    }

    public class b extends c.e {
        public b() {
        }

        @Override // c.e
        public boolean e(int i2) {
            if (!o1.u.k0(App.c(), "com.syu.rearcamera")) {
                return false;
            }
            if (o1.u.S("com.syu.rearcamera")) {
                o1.u.R0("com.syu.rearcamera");
                return true;
            }
            o1.u.H0("com.syu.rearcamera", "com.syu.exdvr.ActivityLaunch");
            return true;
        }

        @Override // c.e
        public boolean f(int i2, int i3) {
            return false;
        }
    }

    public class c implements ui.a.g {
        public c() {
        }

        @Override // ui.a.g
        public int a() {
            return 0;
        }

        @Override // ui.a.g
        public String b(int i2, int i3) {
            if (i2 > 1920) {
                return "ui/vol/yufeng/1200/";
            }
            return "ui/vol/yufeng/1024/";
        }
    }

    public class d implements Bar.a {
        public d() {
        }

        @Override // ui.Bar.a
        public void a(int i2, boolean z2) {
            y2.this.E = z2;
            if (z2) {
                u0.d.Q(i2);
            }
        }

        @Override // ui.Bar.a
        public void b() {
            y2.this.C.o();
        }

        @Override // ui.Bar.a
        public void c() {
        }

        @Override // ui.Bar.a
        public void d() {
        }
    }

    public class e implements ui.a.f {
        public e() {
        }

        @Override // ui.a.f
        public void a(boolean z2) {
            if (z2) {
                return;
            }
            y2.this.E = false;
        }
    }

    public class f implements Bar.a {
        public f() {
        }

        @Override // ui.Bar.a
        public void a(int i2, boolean z2) {
            if (z2) {
                y0.h.u0(i2);
            }
        }

        @Override // ui.Bar.a
        public void b() {
            y2.this.D.o();
        }

        @Override // ui.Bar.a
        public void c() {
        }

        @Override // ui.Bar.a
        public void d() {
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            y0.h.u0(-5);
        }
    }

    public class h implements ui.a.f {
        public h() {
        }

        @Override // ui.a.f
        public void a(boolean z2) {
            if (z2) {
                y0.g.f18089d.a(y2.this.I, 1);
                y0.g.f18090e.a(y2.this.I, 1);
            }
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int iCmd_17_get_led_colors = ToolsJni.cmd_17_get_led_colors();
            if (iCmd_17_get_led_colors != 0 && u0.b.f17315f == 0) {
                o1.q0.G(0);
            } else {
                if (iCmd_17_get_led_colors == 0 || u0.b.f17315f != 1) {
                    return;
                }
                o1.q0.G(1);
            }
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y2 y2Var = y2.this;
            ui.a aVar = y2Var.C;
            if (aVar != null) {
                if (y2Var.E) {
                    aVar.show();
                }
                y2.this.C.s(u0.b.K, false);
            }
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o1.m.a().post(y2.this.F);
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ui.a aVar = y2.this.D;
            if (aVar != null) {
                aVar.s(y0.f.f18032c, y0.f.f18050i == 1);
            }
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o1.m.a().post(y2.this.H);
        }
    }

    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(1, 0, 165);
        }
    }

    public class o implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16632a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16633b = 3;

        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u0.i iVarL3 = u0.i.l3();
            int i2 = iVarL3.A;
            int i3 = this.f16632a;
            if (i2 == i3 && iVarL3.B == this.f16633b) {
                return;
            }
            if (i3 == 0 && iVarL3.B == 3) {
                o1.j.f(y2.this.J);
                o1.j.c(y2.this.J, 2000L);
            }
            this.f16632a = iVarL3.A;
            this.f16633b = iVarL3.B;
        }
    }

    public class p extends c.e {
        public p() {
        }

        @Override // c.e
        public boolean e(int i2) {
            if (!g.f.f(7)) {
                return false;
            }
            o1.u.C0("com.syu.eq.dialog", "com.syu.eq");
            return true;
        }

        @Override // c.e
        public boolean f(int i2, int i3) {
            return false;
        }
    }

    public class q extends c.e {
        public q() {
        }

        @Override // c.e
        public boolean e(int i2) {
            ui.a aVar = y2.this.C;
            if (aVar == null) {
                return false;
            }
            aVar.show();
            return false;
        }

        @Override // c.e
        public boolean f(int i2, int i3) {
            return false;
        }
    }

    public class r extends c.e {
        public r() {
        }

        @Override // c.e
        public boolean e(int i2) {
            ui.a aVar = y2.this.C;
            if (aVar == null) {
                return false;
            }
            aVar.show();
            return false;
        }

        @Override // c.e
        public boolean f(int i2, int i3) {
            return false;
        }
    }

    @Override // n0.d4
    public void H3(AudioDevice audioDevice) {
        super.H3(audioDevice);
        String strO = o1.s0.o("sys.fyt.bluetooth_type", "0");
        if (audioDevice instanceof C32107) {
            audioDevice.L0(6, C32107.CHANNEL.AUX.f15227a);
            if (strO.equals("2") || strO.equals("4") || strO.equals("6") || strO.equals("7")) {
                C32107.CHANNEL channel = C32107.CHANNEL.TV;
                audioDevice.L0(2, channel.f15227a);
                audioDevice.L0(3, channel.f15227a);
                return;
            }
            return;
        }
        if (audioDevice instanceof C7729) {
            AudioDevice.Q0(M);
            if (strO.equals("2") || strO.equals("4") || strO.equals("6") || strO.equals("7")) {
                C7729.CHANNEL channel2 = C7729.CHANNEL.IN4;
                audioDevice.L0(2, channel2.f15581a);
                audioDevice.L0(3, channel2.f15581a);
            }
        }
    }

    @Override // n0.d4
    public void I3(e1.c cVar) {
        super.I3(cVar);
        if (cVar instanceof e1.e) {
            if (!o1.s0.t(o1.s0.o("persist.lsec.bbatype", ProxyProperties.LOCAL_EXCL_LIST))) {
                cVar.v(5, 2);
                return;
            }
            if (o1.s0.m("ro.fyt.uiid", 0) == 2) {
                cVar.v(5, 3);
            } else {
                cVar.v(5, 4);
            }
            cVar.v(4, 2);
            cVar.v(7, 2);
        }
    }

    @Override // n0.a, n0.d4
    public void L3() {
        w0.d.R = 0;
        w0.d.S = 1;
        C32107.E1 = 3;
        C32107.D1 = 10;
        C32107.F1 = new int[]{0, 26, 24, 22, 21, 20, 19, 18, 17, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 15, 15, 13, 11, 9, 7, 5, 3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        u0.b.S3 = 1;
        k4.f16509c = "YUF";
        m1.a.f13559d = 274;
        c.h hVarG = c.h.g(App.c());
        hVarG.b();
        hVarG.a(new c.h.b(0, 1, a.b.f27o, a.b.f28p));
        hVarG.a(new c.h.b(1, null, a.b.f23k, a.b.f24l));
        hVarG.a(new c.h.b(4, 3, a.b.f23k, "com.syu.bt.act.ActBtAvStart", a.b.f24l));
        hVarG.a(new c.h.b(2, 8, a.b.f37y, a.b.f38z));
        hVarG.a(new c.h.b(3, 9, a.b.A, a.b.B));
        hVarG.a(new c.h.b(5, null, "Navi", "Navi"));
        r0.a aVarX2 = r0.a.X2();
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.clear();
        sparseIntArray.put(23, 4);
        sparseIntArray.put(24, 4);
        sparseIntArray.put(22, 3);
        sparseIntArray.put(21, 187);
        sparseIntArray.put(25, 569);
        sparseIntArray.put(26, 570);
        sparseIntArray.put(27, 25);
        sparseIntArray.put(28, 24);
        sparseIntArray.put(33, 572);
        sparseIntArray.put(34, 571);
        aVarX2.d3(sparseIntArray, false);
        c.f.e().k(572, new p());
        c.f.e().k(569, new q());
        c.f.e().k(570, new r());
        c.f.e().k(BluetoothClass.Device.PHONE_CORDLESS, new a());
        c.f.e().k(539, new b());
    }

    @Override // n0.d4
    public void M2() throws Throwable {
        super.M2();
        o1.u.F0("com.synmoon.carkit", "com.synmoon.carkit.service.StartUvcService");
    }

    @Override // n0.d4
    public void U2() throws Throwable {
        super.U2();
    }

    @Override // n0.a, n0.d4
    public void X2() throws Throwable {
        super.X2();
        u0.b.Z3 = false;
    }

    @Override // n0.d4
    public void a3() throws Throwable {
        super.a3();
        u0.b.Z3 = false;
        u0.c.f17371c.a(this.L, 1);
    }

    @Override // n0.a, n0.d4
    public void j3() {
        super.j3();
        c cVar = new c();
        ui.a aVarA = new ui.a.d().p(cVar.b(a.f.w(), a.f.i())).h(5).u(0).l("brightness.png").c("brightness_bar.png").d("brightness_bar_p.png").i(false).n(new d()).a();
        this.C = aVarA;
        aVarA.r(1);
        this.C.q(new e());
        ui.a aVarA2 = new ui.a.d().p(cVar.b(a.f.w(), a.f.i())).h(48).u(0).l("volume.png").g("volume_mute.png").c("volume_bar.png").d("volume_bar_p.png").o(y0.f.f18044g).i(false).m(new g()).n(new f()).a();
        this.D = aVarA2;
        aVarA2.r(1);
        this.D.q(new h());
        a.f.D(this.D);
        u0.c.L.a(this.G, 0);
        u0.c.N.a(this.K, 1);
    }

    @Override // n0.d4, f1.o.c
    public void x0(f1.q qVar) {
        super.x0(qVar);
        if (qVar != null && (qVar instanceof f1.b)) {
            if (!o1.s0.t(o1.s0.o("persist.lsec.bbatype", ProxyProperties.LOCAL_EXCL_LIST))) {
                qVar.G(5, 2);
                return;
            }
            if (o1.s0.m("ro.fyt.uiid", 0) == 2) {
                qVar.G(5, 3);
            } else {
                qVar.G(5, 4);
            }
            qVar.G(4, 2);
            qVar.G(7, 2);
        }
    }

    @Override // n0.d4
    public void x3() throws Throwable {
        super.x3();
        int[] iArrE = o1.s0.E(o1.s0.o("ro.syu.brightLevelOfDay", ProxyProperties.LOCAL_EXCL_LIST));
        int[] iArrE2 = o1.s0.E(o1.s0.o("ro.syu.brightLevelOfNight", ProxyProperties.LOCAL_EXCL_LIST));
        u0.b.Y2 = o1.s0.h(iArrE, 2) ? iArrE : new int[]{10, 60, 100};
        if (!o1.s0.h(iArrE, 2)) {
            iArrE2 = new int[]{10, 60, 100};
        }
        u0.b.Z2 = iArrE2;
        h1.a.d().f2559h = 1;
    }
}
