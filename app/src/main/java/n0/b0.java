package n0;

import android.os.Bundle;
import com.syu.jni.SyuJniNative;
import com.syu.jni.ToolsJni;

/* JADX INFO: loaded from: classes2.dex */
public class b0 extends d4 {
    public int B = 0;
    public Runnable C = new d();
    public Runnable D = new e();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.P0 == 1) {
                u0.b.w4[1] = 27;
            } else {
                u0.b.w4[1] = 1;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 == 0) {
                Bundle bundle = new Bundle();
                bundle.putInt("param0", 0);
                SyuJniNative.getInstance().syu_jni_command(31, bundle, null);
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16371a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f16372b;

        public c(int i2) {
            this.f16372b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.e.e() != this.f16372b) {
                l4.i(this);
                return;
            }
            int i2 = this.f16371a + 1;
            this.f16371a = i2;
            if (i2 >= 2) {
                this.f16371a = 0;
                float fP = o1.q0.p();
                int i3 = (int) fP;
                u0.d.c0(o1.o0.a(i3, 0, 255));
                if (b0.this.B != fP) {
                    b0.this.B = i3;
                    if (b0.this.B >= 90 && u0.b.f17301a0 == 1) {
                        ToolsJni.cmd_31_fan_en(1);
                    } else if (b0.this.B < 85) {
                        ToolsJni.cmd_31_fan_en(0);
                    }
                }
            }
            if (u0.b.f17301a0 == 0) {
                ToolsJni.cmd_31_fan_en(0);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.f.f18026a != 1) {
                return;
            }
            y0.f.f18081x0[0] = 17;
            int[] iArr = y0.f.f18083y0;
            iArr[0] = 20;
            iArr[6] = 7;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17315f == 0 && y0.f.f18026a == 1) {
                y0.b.x();
            }
        }
    }

    @Override // n0.d4
    public void C3() {
        super.C3();
        y0.g.f18086a.d(this.C);
        u0.c.f17371c.d(this.D);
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
        l4.a(new c(g.e.e()));
    }

    @Override // n0.d4
    public void X2() throws Throwable {
        u0.b.S3 = 0;
        super.X2();
    }

    @Override // n0.d4
    public void b3() {
        g.f.l();
        W3();
        if (g.e.g() == 1) {
            u0.b.w4[5] = 25;
            u0.c.J.a(new a(), 1);
        } else if (g.e.g() == 2) {
            u0.b.w4[3] = 6;
        }
        u0.c.f17381m.a(new b(), 1);
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "OWA";
        m1.a.f13559d = 40;
        e.b.f1629b = 1;
        super.j3();
        y0.g.f18086a.a(this.C, 0);
        u0.b.X2 = 40;
        int[] iArr = u0.b.k3;
        iArr[12] = -1;
        iArr[11] = -1;
        iArr[13] = -1;
        u0.c.f17371c.a(this.D, 0);
        if (k4.f16507a == 6) {
            u0.b.S3 = 1;
        }
    }
}
