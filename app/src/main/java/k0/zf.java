package k0;

import android.os.SystemProperties;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class zf extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12861c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12862d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 2}, new int[]{6, 26}, new int[]{7, 12}, new int[]{8, 5}, new int[]{36, 18}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f12863e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f12864f = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zf zfVar = zf.this;
            byte b2 = (byte) (zfVar.f12863e + 1);
            zfVar.f12863e = b2;
            if (b2 > 5) {
                l0.b0.o0(zfVar.f12864f);
                zf.this.f12863e = (byte) 0;
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8824a = new String[]{"com.syu.canbus"};
        } else {
            this.f8513a.f8824a = null;
        }
        ot otVar = this.f8513a;
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8832i = 0;
        otVar.f8840q = 1;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2;
        int i4;
        int i5;
        byte b3 = bArr[i2];
        if (b3 == 1) {
            byte b4 = bArr[i2 + 2];
            byte b5 = bArr[i2 + 3];
            this.f12861c = b4 & 255;
            int i6 = 0;
            while (true) {
                iArr = this.f12862d;
                if (i6 >= iArr.length) {
                    break;
                }
                int i7 = this.f12861c;
                if (i7 == iArr[i6][0]) {
                    if (i7 == 0) {
                        break;
                    }
                    this.f12860b = i6;
                    break;
                }
                i6++;
            }
            int i8 = b5 & 255;
            if (i8 == 1) {
                if (i6 >= iArr.length || (b2 = this.f12863e) != 0) {
                    return;
                }
                this.f12863e = (byte) (b2 + 1);
                l0.b0.l0(iArr[i6][1], 0);
                l0.b0.a(this.f12864f);
                return;
            }
            if (i8 == 0) {
                int i9 = this.f12860b;
                if (i9 < iArr.length && i9 != 255) {
                    l0.b0.l0(iArr[i9][1], 1);
                    l0.b0.o0(this.f12864f);
                    this.f12863e = (byte) 0;
                }
                this.f12860b = 255;
                return;
            }
            return;
        }
        if (b3 != 3) {
            if (b3 != 38) {
                if (b3 != 48) {
                    return;
                }
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            } else {
                int i10 = i2 + 3;
                if ((bArr[i10] & 128) != 0) {
                    st.m(bArr[i2 + 2], bArr[i10], 32768, false, 11820);
                    return;
                } else {
                    st.i(bArr[i2 + 2], bArr[i10], true, 11820);
                    return;
                }
            }
        }
        byte b6 = bArr[i2 + 2];
        byte b7 = bArr[i2 + 3];
        int i11 = i2 + 4;
        byte b8 = bArr[i11];
        int i12 = i2 + 5;
        byte b9 = bArr[i12];
        byte b10 = bArr[i2 + 6];
        byte b11 = bArr[i2 + 8];
        st.z0(21, (b6 >> 0) & 15);
        st.z0(16, (b6 >> 4) & 1);
        st.z0(65, (b6 >> 5) & 1);
        st.z0(10, (b6 >> 7) & 1);
        int i13 = (b7 >> 0) & 1;
        st.z0(18, i13);
        st.z0(19, (b7 >> 1) & 1);
        st.z0(20, (b7 >> 2) & 1);
        st.z0(77, i13);
        st.z0(52, (b7 >> 6) & 1);
        st.z0(55, (b7 >> 7) & 1);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i5 = b8;
            i4 = b9;
            i5 = bArr[i12] & 255;
            i4 = bArr[i11] & 255;
        }
        i5 = b8;
        i4 = b9;
        int i14 = i5 & 255;
        if (i5 == 0) {
            st.z0(27, -2);
        } else if (i5 == 31) {
            st.z0(27, -3);
        } else {
            st.z0(27, i14);
        }
        int i15 = i4 & 255;
        if (i4 == 0) {
            st.z0(28, -2);
        } else if (i4 == 31) {
            st.z0(28, -3);
        } else {
            st.z0(28, i15);
        }
        st.z0(12, 3 & (b10 >> 0));
        st.z0(13, (b11 >> 2) & 1);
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
        z.k.s(227, 113, 2, iArr[0], iArr[1]);
    }
}
