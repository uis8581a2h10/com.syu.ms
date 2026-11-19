package n0;

import com.syu.jni.ToolsJni;
import module.sound.AudioDevice;
import module.sound.C32107;

/* JADX INFO: loaded from: classes2.dex */
public class h0 extends d4 {
    public int B;
    public int C;
    public int D = 0;
    public Runnable E = new b();

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16477a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f16478b;

        public a(int i2) {
            this.f16478b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.e.e() != this.f16478b) {
                l4.i(this);
                return;
            }
            int i2 = this.f16477a + 1;
            this.f16477a = i2;
            if (i2 >= 2) {
                this.f16477a = 0;
                float fP = o1.q0.p();
                int i3 = (int) fP;
                u0.d.c0(o1.o0.a(i3, 0, 255));
                if (h0.this.D != fP) {
                    h0.this.D = i3;
                    if (h0.this.D >= 90) {
                        ToolsJni.cmd_31_fan_en(1);
                    } else if (h0.this.D < 85) {
                        ToolsJni.cmd_31_fan_en(0);
                    }
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.f.f18026a != 2) {
                return;
            }
            int[] iArr = y0.f.f18081x0;
            iArr[0] = 10;
            iArr[1] = 10;
            iArr[5] = 10;
            iArr[6] = 3;
            iArr[7] = 5;
            System.arraycopy(new int[]{9, 15, 22, 30, 37, 45, 55, 65, 78, 88, 96, 102, 108, 114, 120, 126, 132, 138, 146, 152, 158, 164, 169, 174, 180, 186, 189, 192, 195, 198, 200, 202, 203, 204, 205, 207}, 0, y0.d.f18021l, 1, 36);
            y0.h.M();
        }
    }

    @Override // n0.d4
    public void C3() {
        super.C3();
        y0.g.f18086a.d(this.E);
        y0.b.f17953h = this.B;
        y0.b.f17954i = this.C;
    }

    @Override // n0.d4
    public void H3(AudioDevice audioDevice) {
        super.H3(audioDevice);
        if (audioDevice instanceof C32107) {
            audioDevice.L0(14, C32107.CHANNEL.AUX.f15227a);
        } else if (audioDevice instanceof module.sound.a) {
            audioDevice.L0(14, 1);
        }
    }

    @Override // n0.d4
    public void P2() {
        if (g.e.e() != 6) {
            z.a.f18168w.a("/dev/snd/sound_spectrogram");
            z.k.c();
        } else {
            u0.b.w4[3] = 6;
            y0.d.r();
            y0.d.x();
            z.k.g("/dev/ttyS0");
        }
    }

    public final void W3() {
        l4.a(new a(g.e.e()));
    }

    @Override // n0.d4
    public void Z2() {
        g.f.j();
    }

    @Override // n0.d4
    public void a3() {
        g.f.k();
        if (e1.a.f1692a == 5) {
            u0.b.w4[5] = 4;
        }
    }

    @Override // n0.d4
    public void b3() {
        u0.b.n2 = true;
        g.f.l();
        W3();
        if (g.e.g() != 1) {
            if (g.e.g() == 2) {
                u0.b.w4[3] = 6;
                y0.d.f18011b[14] = 6;
                return;
            }
            return;
        }
        this.B = y0.b.f17953h;
        y0.b.f17953h = 8;
        this.C = y0.b.f17954i;
        y0.b.f17954i = 10;
        if (g.e.e() == 11 || g.e.e() == 16 || g.e.e() == 14 || g.e.e() == 15) {
            u0.b.w4[5] = 24;
        }
        u0.b.x4[5] = 4;
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "FY";
        h0.c.f2503j0 = 3;
        m1.a.f13559d = 52;
        u0.b.f17364x0 = 0;
        u0.b.Y3 = true;
        super.j3();
        y0.g.f18086a.a(this.E, 0);
        o1.u.f16978a = 1;
        y0.f.f18062o = 500;
    }
}
