package k0;

import android.os.SystemProperties;
import android.text.Spanned;

/* JADX INFO: renamed from: k0.if, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public class Cif extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f6499b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f6500c = new b();

    /* JADX INFO: renamed from: k0.if$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o1.m.a().postDelayed(Cif.this.f6500c, 2000L);
        }
    }

    /* JADX INFO: renamed from: k0.if$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, 137, 1, 10);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f6499b, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 1;
        otVar.f8831h = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
        if (b2 != 33) {
            if (b2 == 36) {
                byte b3 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (b3 >> 6) & 1);
                    st.z0(1, (b3 >> 7) & 1);
                } else {
                    st.z0(2, (b3 >> 7) & 1);
                    st.z0(1, (b3 >> 6) & 1);
                }
                st.z0(4, (b3 >> 5) & 1);
                st.z0(3, (b3 >> 4) & 1);
                st.z0(5, (b3 >> 3) & 1);
            } else if (b2 != 41) {
                if (b2 == 48) {
                    st.M(new String(bArr, i2 + 2, i3 - 2));
                    return;
                }
                if (b2 == 104) {
                    st.z0(112, (bArr[i2 + 2] & 255) | ((bArr[i2 + 3] << 8) & 65280));
                    return;
                }
                if (b2 != 112) {
                    if (b2 != 113) {
                        return;
                    }
                    st.z0(109, ((bArr[i2 + 8] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 6] & 255));
                    st.z0(110, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 4] & 255));
                    st.z0(111, (bArr[i2 + 2] & 255) | ((bArr[i2 + 3] << 8) & 65280));
                    return;
                }
                st.z0(100, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 3] & 255));
                st.z0(99, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 5] & 255));
                st.z0(102, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 7] & 255));
                st.z0(101, ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 9] & 255));
                st.z0(104, bArr[i2 + 2] & 255);
                st.z0(103, bArr[i2 + 11] & 255);
                return;
            }
            st.i(bArr[i2 + 2], bArr[i2 + 3], true, 6303);
            return;
        }
        int i4 = bArr[i2 + 2] & 255;
        int i5 = bArr[i2 + 3] & 255;
        int i6 = i2 + 4;
        int i7 = bArr[i6] & 255;
        int i8 = i2 + 5;
        int i9 = bArr[i8] & 255;
        int i10 = bArr[i2 + 6] & 255;
        st.z0(10, (i4 >> 7) & 1);
        st.z0(11, (i4 >> 6) & 1);
        st.z0(12, (i4 >> 5) & 1);
        st.z0(16, (i4 >> 4) & 1);
        st.z0(13, (i4 >> 3) & 1);
        st.z0(14, (i4 >> 2) & 1);
        st.z0(15, (i4 >> 1) & 1);
        st.z0(18, (i5 >> 7) & 1);
        st.z0(19, (i5 >> 6) & 1);
        int i11 = i5 >> 5;
        st.z0(20, i11 & 1);
        st.z0(77, i11 & 7);
        st.z0(21, 15 & (i5 >> 0));
        st.z0(37, (i10 >> 6) & 1);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i7 = bArr[i8] & 255;
            i9 = bArr[i6] & 255;
        }
        if (i7 == 0) {
            st.z0(27, -2);
        } else if (i7 != 127) {
            st.z0(27, i7);
        } else {
            st.z0(27, -3);
        }
        if (i9 == 0) {
            st.z0(28, -2);
        } else if (i9 != 127) {
            st.z0(28, i9);
        } else {
            st.z0(28, -3);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f6499b);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 114) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
