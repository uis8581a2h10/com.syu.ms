package n0;

/* JADX INFO: loaded from: classes2.dex */
public class q0 extends d4 {
    public Runnable B = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.f.f18026a != 2) {
                return;
            }
            if (g.e.a() == 6) {
                System.arraycopy(new int[]{2, 5, 9, 13, 24, 36, 48, 60, 73, 88, 96, 102, 108, 114, 120, 126, 132, 138, 146, 152, 158, 164, 169, 174, 180, 186, 189, 192, 195, 198, 200, 202, 203, 204, 205, 207}, 0, y0.d.f18021l, 1, 36);
                y0.d.q();
            } else {
                System.arraycopy(new int[]{9, 15, 22, 30, 37, 45, 55, 65, 78, 88, 96, 102, 108, 114, 120, 126, 132, 138, 146, 152, 158, 164, 169, 174, 180, 186, 189, 192, 195, 198, 200, 202, 203, 204, 205, 207}, 0, y0.d.f18021l, 1, 36);
                y0.d.q();
            }
            y0.h.M();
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
        if (g.e.a() == 8 && (cVar instanceof e1.e)) {
            cVar.v(5, 4);
        }
    }

    @Override // n0.d4
    public void P2() {
        if (g.e.e() == 8) {
            u0.b.S2 = 100;
            u0.b.U2 = 100;
        } else {
            u0.b.S2 = 0;
            u0.b.U2 = 0;
        }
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

    @Override // n0.d4
    public void X2() throws Throwable {
        super.X2();
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "JY";
        m1.a.f13559d = 67;
        y0.f.X0 = 1;
        y0.f.W0 = 5;
        u0.b.S3 = 1;
        if (k4.f16507a == 4) {
            e.b.f1629b = 1;
        }
        super.j3();
        y0.g.f18086a.a(this.B, 0);
        u0.b.j2 = true;
    }
}
