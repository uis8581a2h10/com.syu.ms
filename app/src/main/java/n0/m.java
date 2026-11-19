package n0;

import android.bluetooth.BluetoothClass;
import android.content.Intent;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class m extends d4 {
    public Runnable B = new c();

    public class a implements o1.o {
        public a() {
        }

        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 != -3) {
                return true;
            }
            int[] iArr2 = u0.b.f17361w == 0 ? u0.b.Y2 : u0.b.Z2;
            int length = iArr2.length;
            int iC = o1.n0.c(iArr2, u0.b.K) - 1;
            if (u0.b.f17327j == 1 && u0.b.f17315f != 0) {
                u0.d.N(0);
                return true;
            }
            if (iC > -1 && iC < length) {
                u0.d.V(o1.o0.a(iArr2[iC], 0, u0.b.Q));
                o1.n0.b();
            } else if (iC == -1) {
                u0.d.N(1);
                a.i.a0(200L);
                u0.d.V(u0.b.Q);
            }
            return true;
        }
    }

    public class b extends c.e {
        public b() {
        }

        @Override // c.e
        public boolean e(int i2) {
            if (!o1.u.k0(App.c(), "com.example.sg467.newalarm")) {
                return false;
            }
            Intent intent = new Intent("com.syu.ms");
            intent.putExtra("command", "KEYCODE_VOICE");
            intent.setPackage("com.example.sg467.newalarm");
            intent.setFlags(32);
            App.c().sendBroadcast(intent);
            return true;
        }

        @Override // c.e
        public boolean f(int i2, int i3) {
            return false;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.f.f18026a != 1) {
                return;
            }
            y0.f.f18081x0[0] = 8;
        }
    }

    @Override // n0.d4
    public void C3() {
        super.C3();
        y0.g.f18086a.d(this.B);
    }

    @Override // n0.d4
    public void I3(e1.c cVar) {
        super.I3(cVar);
        if (g.e.a() == 7 && (cVar instanceof e1.e)) {
            cVar.v(5, 3);
        }
    }

    @Override // n0.d4
    public void P2() {
        if (g.e.e() == 6) {
            u0.b.w4[3] = 6;
            y0.d.r();
            y0.d.x();
            z.k.g("/dev/ttyS0");
        } else {
            z.a.f18168w.a("/dev/snd/sound_spectrogram");
            z.k.c();
            z.k.f("/dev/ttyS0");
            int[] iArr = y0.b.f17947b;
            iArr[4] = iArr[7];
            u0.b.w4[7] = 22;
        }
        o0.e.f16782l0 = 8;
        o0.e.f16784m0 = 9;
    }

    @Override // n0.d4
    public void S2() throws Throwable {
        g.g gVar = g.e.f2290a;
        if (gVar != null && (gVar instanceof g.j)) {
            ((g.j) gVar).b0(1);
        }
        super.S2();
        o0.e.f16782l0 = 8;
        o0.e.f16784m0 = 9;
    }

    @Override // n0.d4
    public void X2() throws Throwable {
        super.X2();
        c.f.e().k(BluetoothClass.Device.PHONE_MODEM_OR_GATEWAY, new b());
    }

    @Override // n0.d4
    public void b3() {
        u0.b.n2 = true;
        g.f.l();
        if (g.e.g() == 1) {
            u0.b.w4[7] = 22;
        } else if (g.e.g() == 2) {
            u0.b.w4[3] = 6;
        }
        o0.e.f16782l0 = 8;
        o0.e.f16784m0 = 9;
        if (o1.q0.v()) {
            return;
        }
        if (g.e.e() == 8) {
            u0.b.S2 = 100;
            u0.b.U2 = 100;
        } else {
            u0.b.S2 = 0;
            u0.b.U2 = 0;
        }
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "SBD";
        m1.a.f13559d = 19;
        u0.b.Y3 = true;
        super.j3();
        y0.g.f18086a.a(this.B, 0);
    }

    @Override // n0.d4
    public void x3() throws Throwable {
        super.x3();
        u0.b.b3 = new a();
    }
}
