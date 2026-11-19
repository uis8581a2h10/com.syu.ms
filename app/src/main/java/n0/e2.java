package n0;

/* JADX INFO: loaded from: classes2.dex */
public class e2 extends d4 {
    public int B = 0;
    public int C = -1;
    public int D = -1;
    public Runnable E = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e2 e2Var = e2.this;
            if (e2Var.C == y0.f.Q0 && e2Var.D == u0.b.m4) {
                return;
            }
            int i2 = y0.f.Q0;
            e2Var.C = i2;
            int i3 = u0.b.m4;
            e2Var.D = i3;
            if (h0.c.G == 0) {
                if (i2 == 1 || i3 == 1) {
                    z.k.s(1, 0, 178);
                } else {
                    z.k.s(1, 0, 177);
                }
            }
        }
    }

    @Override // n0.d4
    public void C3() {
        super.C3();
        y0.g.f18105t.d(this.E);
        u0.c.G.d(this.E);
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
            if (g.e.e() == 7) {
                y0.b.r();
            }
        }
        if (o1.q0.v()) {
            h0.c.f2507l0 = true;
        }
    }

    @Override // n0.d4
    public void b3() {
        g.f.l();
        if (g.e.g() != 1 && g.e.g() == 2) {
            u0.b.w4[3] = 6;
        }
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "MWS";
        m1.a.f13559d = 131;
        super.j3();
        if (o1.q0.v()) {
            u0.b.S2 = 50;
            u0.b.U2 = 50;
        }
        y0.g.f18105t.a(this.E, 1);
        u0.c.G.a(this.E, 1);
    }
}
