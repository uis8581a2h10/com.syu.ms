package k0;

import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class ct extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4225b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f4226c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f4227d = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(ct.this.f4227d);
            ct.this.f4225b = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f4226c, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8832i = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        a.f.p().t(LogType.CANBUS, "222 = " + o1.b0.d(bArr, i2, i3));
        if (bArr[i2 + 3] != 8) {
            return;
        }
        int i4 = i2 + 4;
        if (((bArr[i4] >> 7) & 1) == 1) {
            l0.b0.l0(7, 0);
            l0.b0.l0(7, 1);
            return;
        }
        if (((bArr[i4] >> 6) & 1) == 1) {
            l0.b0.l0(8, 0);
            l0.b0.l0(8, 1);
            return;
        }
        if (((bArr[i4] >> 5) & 1) == 1) {
            l0.b0.l0(3, 0);
            l0.b0.l0(3, 1);
            return;
        }
        if (((bArr[i4] >> 4) & 1) == 1) {
            l0.b0.l0(4, 0);
            l0.b0.l0(4, 1);
            return;
        }
        if (((bArr[i4] >> 3) & 1) == 1) {
            l0.b0.l0(2, 0);
            l0.b0.l0(2, 1);
            return;
        }
        if (((bArr[i4] >> 2) & 1) == 1) {
            l0.b0.l0(12, 0);
            l0.b0.l0(12, 1);
            return;
        }
        if (((bArr[i4] >> 1) & 1) == 1) {
            l0.b0.l0(32, 0);
            l0.b0.l0(32, 1);
            return;
        }
        if (((bArr[i4] >> 0) & 1) == 1) {
            l0.b0.l0(33, 0);
            l0.b0.l0(33, 1);
            return;
        }
        int i5 = i2 + 5;
        if (((bArr[i5] >> 7) & 1) == 1) {
            int i6 = u0.b.f17315f;
            if (i6 != 0) {
                u0.d.U1(0);
                return;
            } else {
                if (i6 == 0) {
                    u0.d.U1(1);
                    return;
                }
                return;
            }
        }
        if (((bArr[i5] >> 6) & 1) == 1) {
            l0.b0.l0(21, 0);
            l0.b0.l0(21, 1);
            return;
        }
        if (((bArr[i5] >> 5) & 1) == 1) {
            l0.b0.l0(16, 0);
            l0.b0.l0(16, 1);
            return;
        }
        if (((bArr[i5] >> 4) & 1) == 1) {
            l0.b0.l0(18, 0);
            l0.b0.l0(18, 1);
            return;
        }
        if (((bArr[i5] >> 3) & 1) == 1) {
            l0.b0.l0(18, 0);
            l0.b0.l0(18, 1);
        } else if (((bArr[i5] >> 2) & 1) == 1) {
            l0.b0.l0(26, 0);
            l0.b0.l0(26, 1);
        } else if (((bArr[i5] >> 1) & 1) == 1) {
            l0.b0.l0(25, 0);
            l0.b0.l0(25, 1);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f4226c);
        l0.b0.p0(this.f4227d);
    }
}
