package k0;

import android.os.SystemProperties;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class th extends nt {
    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        this.f8513a.f8824a = new String[]{"com.syu.canbus"};
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        } else {
            this.f8513a.f8832i = 1;
        }
        ot otVar = this.f8513a;
        otVar.f8828e = 0;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7 = bArr[i2] & 255;
        if (i7 != 33) {
            if (i7 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            } else {
                if (i7 == 125 && (bArr[i2 + 2] & 255) == 1) {
                    int i8 = i2 + 3;
                    l0.c0.a((bArr[i8] >> 3) & 1, (bArr[i8] >> 4) & 1, 0);
                    o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i8] & 255}, null, null);
                    return;
                }
                return;
            }
        }
        byte b2 = bArr[i2 + 2];
        byte b3 = bArr[i2 + 3];
        byte b4 = bArr[i2 + 4];
        int i9 = i2 + 5;
        byte b5 = bArr[i9];
        int i10 = i2 + 6;
        byte b6 = bArr[i10];
        st.z0(10, (b2 >> 7) & 1);
        st.z0(11, (b2 >> 3) & 1);
        st.z0(12, (b2 >> 2) & 1);
        st.z0(13, (b2 >> 6) & 1);
        st.z0(16, (b2 >> 0) & 1);
        st.z0(65, (b2 >> 1) & 1);
        st.z0(21, b3 & 255);
        int i11 = b4 & 255;
        if (i11 != 0) {
            if (i11 == 1) {
                i4 = 0;
                i6 = 1;
            } else if (i11 == 2) {
                i4 = 0;
                i6 = 0;
                i5 = 1;
            } else if (i11 != 3) {
                i4 = 0;
                i6 = 0;
            } else {
                i6 = 0;
                i4 = 1;
                i5 = 1;
            }
            i5 = i6;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 1;
        }
        st.z0(18, i4);
        st.z0(19, i6);
        st.z0(20, i5);
        st.z0(77, i11);
        int i12 = b5;
        int i13 = b6;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i12 = bArr[i10] & 255;
            i13 = bArr[i9] & 255;
        }
        int i14 = i12 & 255;
        if (i14 == 0) {
            st.z0(27, -2);
        } else if (i14 == 255) {
            st.z0(27, -3);
        } else {
            st.z0(27, i14);
        }
        int i15 = i13 & 255;
        if (i15 == 0) {
            st.z0(28, -2);
        } else if (i15 == 255) {
            st.z0(28, -3);
        } else {
            st.z0(28, i15);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 98) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 132, 2, iArr[0], iArr[1]);
    }
}
