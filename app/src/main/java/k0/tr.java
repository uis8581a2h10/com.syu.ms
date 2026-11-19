package k0;

import android.os.SystemProperties;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class tr extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10783b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f10784c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f10785d = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(tr.this.f10785d);
            tr.this.f10783b = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            tr trVar = tr.this;
            int i2 = trVar.f10783b - 1;
            trVar.f10783b = i2;
            if (i2 <= 0) {
                l0.b0.p0(trVar.f10785d);
                tr.this.f10783b = 5;
            } else {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 144, 1, 48);
                }
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(this.f10784c, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
        if (b2 != 8) {
            if (b2 != 48) {
                return;
            }
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        int i4 = bArr[i2 + 2] & 255;
        int i5 = bArr[i2 + 3] & 255;
        st.z0(10, (i4 >> 7) & 1);
        st.z0(53, (i4 >> 6) & 1);
        st.z0(62, (i4 >> 5) & 1);
        st.z0(19, (i5 >> 6) & 1);
        st.z0(20, (i5 >> 5) & 1);
        st.z0(49, (i5 >> 4) & 1);
        st.z0(23, (i5 >> 2) & 1);
        st.z0(24, (i5 >> 1) & 1);
        st.z0(50, (i5 >> 0) & 1);
        int i6 = i2 + 4;
        st.z0(21, (bArr[i6] >> 4) & 15);
        st.z0(25, (bArr[i6] >> 0) & 15);
        int i7 = i2 + 5;
        int i8 = bArr[i7] & 255;
        int i9 = i2 + 6;
        int i10 = bArr[i9] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i8 = bArr[i9] & 255;
            i10 = bArr[i7] & 255;
        }
        if (i8 == 0) {
            st.z0(27, -2);
        } else if (i8 == 31) {
            st.z0(27, -3);
        } else {
            st.z0(27, (i8 * 5) + 155);
        }
        if (i10 == 0) {
            st.z0(28, -2);
        } else if (i10 == 31) {
            st.z0(28, -3);
        } else {
            st.z0(28, (i10 * 5) + 155);
        }
        int i11 = i2 + 7;
        st.z0(31, (bArr[i11] >> 4) & 15);
        st.z0(29, (bArr[i11] >> 0) & 15);
        int i12 = i2 + 8;
        st.z0(32, (bArr[i12] >> 4) & 15);
        st.z0(30, (bArr[i12] >> 0) & 15);
        st.z0(98, (bArr[i2 + 9] >> 7) & 1);
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f10784c);
        l0.b0.p0(this.f10785d);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 99) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 130, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 144, 1, iArr[0]);
            return;
        }
        if (i2 != 1040) {
            return;
        }
        a.f.p().t(LogType.CANBUS, "FinalCanbus.C_CMD_6606 --- " + o1.b0.e(iArr, 0, iArr.length));
        if (iArr[0] != 0) {
            return;
        }
        z.k.s(227, 130, 2, iArr[1], iArr[2]);
    }
}
