package g;

import android.app.backup.FullBackup;
import android.media.videoeditor.MediaProperties;
import android.util.Log;
import com.syu.jni.ToolsJni;
import f1.q;
import module.sound.AudioDevice;
import module.sound.C7604;
import o1.q0;
import o1.s0;
import o1.y;

/* JADX INFO: loaded from: classes.dex */
public class h extends m {
    public final Runnable R0 = new a();
    public final Runnable S0 = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ToolsJni.cmd_251_Normal_Io_Set(16, u0.i.l3().f17457k != 1 ? 0 : 1);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.i0(u0.b.f17361w);
        }
    }

    public h() {
        f1.e.W = 64;
        this.f2331v0 = this.f2330u0;
        this.f2329t0 = new int[]{64, 0, 53, 37, 64, 8, 0, 68, 20, 70, 21, 8, 64, 0};
        if (e.l()) {
            V(false);
            m1.c.i(200);
        }
    }

    @Override // chip.Chip
    public void L() {
        if (s0.m("sys.fyt.bootvideo", 0) == 0) {
            super.L();
        }
    }

    @Override // g.o, chip.Chip
    public void W() {
        this.f625c = "/dev/i2c-0";
        this.f627d = "/dev/i2c-2";
        this.f628e = "/dev/ttyS2";
        this.f629f = "/dev/ttyS0";
        this.f630g = "/dev/ttyS2";
        this.f631h = "/dev/ttyS0";
        this.f632i = "/dev/ttyS1";
        this.f633j = "/dev/ttyS0";
        Log.e("Qin", "--------->>>  setupDevPath");
    }

    @Override // g.m, g.p, g.o
    public void Y() {
        f1.o.a(new f1.o.f("TP2815", 0), new f1.o.d("/dev/i2c-0", 68, f1.a.class));
        f1.o.a(new f1.o.f("TP2850", 1), new f1.o.d("/dev/i2c-3", 68, f1.b.class));
        f1.o.a(new f1.o.f("TP9963", 1), new f1.o.d("/dev/i2c-3", 68, f1.e.class));
        f1.o.g().A(0, "sys.fyt.main.vc_");
        f1.o.g().A(1, "sys.fyt.sub.vc_");
    }

    @Override // g.p, g.k, g.o, chip.Chip, g.g
    public void a() {
        y0.g.f18095j.d(this.f2374j0);
        y yVar = u0.c.f17371c;
        yVar.d(this.G);
        u0.c.f17376h.d(this.G);
        u0.c.f17374f.d(this.I0);
        u0.c.f17394z.d(this.S0);
        yVar.d(this.J0);
        super.a();
    }

    @Override // g.p, g.k, g.o, chip.Chip, g.g
    public void b() {
        super.b();
        m1.c.i(208);
        ToolsJni.setInputForGpio(5, 1);
        ToolsJni.setInputForGpio(6, 1);
        if (y0.f.f18049h1 == 1) {
            ToolsJni.setInputForGpio(8, 1);
            y0.g.f18095j.a(this.f2374j0, 1);
            u0.c.f17371c.a(this.G, 0);
            u0.c.f17376h.a(this.G, 1);
            this.f642s.postDelayed(this.f2375k0, 100L);
            this.f642s.postDelayed(this.M0, 3000L);
        }
        if (m1.c.k(200)) {
            u0.i.l3().f17444b0.a(this.R0, 1);
        }
        u0.c.f17374f.a(this.I0, 1);
        u0.c.f17394z.a(this.S0, 1);
        u0.c.f17371c.a(this.J0, 1);
    }

    @Override // g.p
    public void g0() {
        ToolsJni.setInputForGpio(8, 1);
        ToolsJni.setInputForGpio(5, 1);
        ToolsJni.setInputForGpio(6, 1);
    }

    @Override // g.m, g.p
    public void h0(int i2, int i3) {
        super.h0(i2, i3);
        int i4 = 15;
        boolean z2 = false;
        if (i3 != 18) {
            i4 = 1;
        } else {
            q qVarD = this.f649z.d(i2);
            if (qVarD != null) {
                qVarD.l(0, MediaProperties.HEIGHT_720, 240);
                qVarD.l(1, MediaProperties.HEIGHT_720, MediaProperties.HEIGHT_288);
                qVarD.F(q.L, FullBackup.APK_TREE_TOKEN);
                qVarD.F(q.M, "b");
            }
            this.f649z.w(2, i2);
            this.f649z.w(3, i2);
            this.f649z.w(4, i2);
            this.f649z.w(5, i2);
            this.f649z.w(6, i2);
            this.f649z.w(7, i2);
            this.f649z.w(8, i2);
            this.f649z.w(9, i2);
            this.f649z.w(15, i2);
            this.f649z.w(16, i2);
            z2 = !this.E;
        }
        if (z2) {
            this.f649z.C(i2, i4);
        }
    }

    public void i0(int i2) {
        ToolsJni.callSystemCtrl(37, i2);
    }

    @Override // g.p, chip.Chip
    public void j(AudioDevice audioDevice) {
        super.j(audioDevice);
        if (audioDevice instanceof C7604) {
            for (int i2 = 1; i2 < 20; i2++) {
                if (i2 == 1) {
                    audioDevice.V0(i2, 3);
                } else if (audioDevice.j0(i2) == 1) {
                    audioDevice.V0(i2, -4);
                }
            }
        }
    }

    @Override // chip.Chip
    public int l() {
        return Math.max(0, (int) q0.s("/sys/devices/virtual/mstar/msys/TEMP_R"));
    }

    @Override // g.m, chip.Chip
    public String u(String str) {
        return this.f627d;
    }
}
