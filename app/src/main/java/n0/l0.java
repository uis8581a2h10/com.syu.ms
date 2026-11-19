package n0;

import k0.st;

/* JADX INFO: loaded from: classes2.dex */
public class l0 extends d4 {
    public Runnable B = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 0) {
                if (u0.b.f17330k != 0) {
                    if (o1.u.T(a.b.O)) {
                        return;
                    }
                    st.t();
                } else if (o1.u.T(a.b.O)) {
                    st.f();
                }
            }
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

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "AB";
        m1.a.f13559d = 56;
        e.b.f1629b = 1;
        super.j3();
        if (o1.q0.v()) {
            u0.b.S2 = 0;
            u0.b.U2 = 0;
        }
    }
}
