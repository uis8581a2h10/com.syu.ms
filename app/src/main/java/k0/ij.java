package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class ij extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6560b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6563e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6561c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f6562d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{4, 13}, new int[]{5, 18}, new int[]{8, 3}, new int[]{9, 4}, new int[]{11, 2}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6564f = 255;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f6565g = {new int[]{1, 25}, new int[]{2, 3}, new int[]{3, 4}, new int[]{4, 21}, new int[]{10, 40}, new int[]{11, 41}, new int[]{12, 42}, new int[]{13, 43}, new int[]{14, 44}, new int[]{15, 45}, new int[]{31, 53}, new int[]{39, 9}, new int[]{67, 64}, new int[]{86, 22}, new int[]{95, 54}, new int[]{96, 39}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6566h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6567i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f6568j = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ij ijVar = ij.this;
            ijVar.f6566h = 0;
            ijVar.f6567i = 0;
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
        otVar.f8838o = 0;
        z.k.s(227, 2, 36, 10, 4);
        u0.c.f17381m.a(this.f6568j, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int[][] iArr2;
        int i7;
        byte b2 = bArr[i2 + 1];
        if (b2 == -90) {
            st.z0(99, bArr[i2 + 2]);
            st.z0(100, bArr[i2 + 3]);
            st.z0(101, bArr[i2 + 4]);
            st.z0(103, bArr[i2 + 5]);
            st.z0(102, bArr[i2 + 7]);
            int i8 = i2 + 8;
            st.z0(104, (bArr[i8] >> 3) & 1);
            st.z0(105, 7 & (bArr[i8] >> 0));
            st.z0(106, bArr[i2 + 9]);
            return;
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 17) {
            this.f6561c = bArr[i2 + 4] & 255;
            int i9 = 0;
            while (true) {
                iArr = this.f6562d;
                if (i9 >= iArr.length) {
                    break;
                }
                int i10 = this.f6561c;
                if (i10 == iArr[i9][0]) {
                    if (i10 == 0) {
                        break;
                    }
                    this.f6560b = i9;
                    break;
                }
                i9++;
            }
            int i11 = this.f6561c;
            if (i11 != 5) {
                if (i11 != 0 && (bArr[i2 + 5] & 255) != 0) {
                    if (i9 < iArr.length) {
                        l0.b0.l0(iArr[i9][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i12 = this.f6560b;
                    if (i12 != 255 && (bArr[i2 + 5] & 255) == 0) {
                        l0.b0.l0(iArr[i12][1], 1);
                    }
                    this.f6560b = 255;
                    return;
                }
            }
            if ((bArr[i2 + 5] & 255) == 1) {
                int i13 = h0.c.E;
                if (i13 != 3) {
                    if (i13 == 4) {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                        return;
                    } else if (i13 != 5) {
                        return;
                    }
                }
                l0.b0.l0(26, 0);
                l0.b0.l0(26, 1);
                return;
            }
            return;
        }
        if (b2 == 26) {
            int i14 = bArr[i2 + 3] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (i14 >> 7) & 1);
                st.z0(1, (i14 >> 6) & 1);
            } else {
                st.z0(1, (i14 >> 7) & 1);
                st.z0(2, (i14 >> 6) & 1);
            }
            st.z0(3, (i14 >> 5) & 1);
            st.z0(4, (i14 >> 4) & 1);
            st.z0(5, (i14 >> 3) & 1);
            st.z0(0, (i14 >> 2) & 1);
            st.i(bArr[i2 + 9], bArr[i2 + 8], true, 540);
            return;
        }
        if (b2 == 49) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            byte b5 = bArr[i2 + 4];
            byte b6 = bArr[i2 + 6];
            byte b7 = bArr[i2 + 7];
            int i15 = i2 + 8;
            byte b8 = bArr[i15];
            int i16 = i2 + 9;
            byte b9 = bArr[i16];
            st.z0(10, (b3 >> 6) & 1);
            st.z0(13, (b3 >> 3) & 1);
            st.z0(11, (b4 >> 6) & 1);
            st.z0(12, (b4 >> 4) & 1);
            st.z0(14, (b4 >> 2) & 1);
            st.z0(16, (b5 >> 5) & 1);
            st.z0(65, (b5 >> 4) & 1);
            int i17 = b6 & 255;
            if (i17 == 3) {
                i4 = 0;
                i5 = 0;
                i6 = 1;
            } else if (i17 != 12) {
                if (i17 == 5) {
                    i4 = 0;
                    i5 = 1;
                } else if (i17 != 6) {
                    i4 = 0;
                    i5 = 0;
                } else {
                    i4 = 0;
                    i6 = 0;
                    i5 = 1;
                }
                i6 = i5;
            } else {
                i5 = 0;
                i4 = 1;
                i6 = 1;
            }
            st.z0(18, i4);
            st.z0(19, i5);
            st.z0(20, i6);
            st.z0(77, i17);
            st.z0(21, b7 & 255);
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                b8 = bArr[i16];
                b9 = bArr[i15];
            }
            byte b10 = b9;
            int i18 = b8 & 255;
            if (i18 == 254) {
                st.z0(27, -2);
            } else if (i18 == 255) {
                st.z0(27, -3);
            } else {
                st.z0(27, i18);
            }
            int i19 = b10 & 255;
            if (i19 == 254) {
                st.z0(28, -2);
                return;
            } else if (i19 == 255) {
                st.z0(28, -3);
                return;
            } else {
                st.z0(28, i19);
                return;
            }
        }
        if (b2 == 97) {
            int i20 = i2 + 3;
            st.z0(109, (bArr[i20] >> 7) & 1);
            st.z0(110, (bArr[i20] >> 4) & 7);
            st.z0(111, (bArr[i20] >> 1) & 7);
            st.z0(112, (bArr[i20] >> 0) & 1);
            st.z0(113, (bArr[i2 + 4] >> 7) & 1);
            return;
        }
        if (b2 == 33) {
            this.f6564f = bArr[i2 + 2] & 255;
            int i21 = 0;
            while (true) {
                iArr2 = this.f6565g;
                if (i21 >= iArr2.length) {
                    break;
                }
                int i22 = this.f6564f;
                if (i22 == iArr2[i21][0]) {
                    if (i22 == 0) {
                        break;
                    }
                    this.f6563e = i21;
                    break;
                }
                i21++;
            }
            if (this.f6564f != 0 && (bArr[i2 + 3] & 255) != 0) {
                if (i21 < iArr2.length) {
                    l0.b0.l0(iArr2[i21][1], 0);
                    return;
                }
                return;
            } else {
                int i23 = this.f6563e;
                if (i23 != 255 && (bArr[i2 + 3] & 255) == 0) {
                    l0.b0.l0(iArr2[i23][1], 1);
                }
                this.f6563e = 255;
                return;
            }
        }
        if (b2 != 34) {
            return;
        }
        byte b11 = bArr[i2 + 2];
        byte b12 = bArr[i2 + 3];
        if (b11 != 1) {
            if (b11 == 2 && b12 != (i7 = this.f6567i)) {
                if (b12 > i7) {
                    for (int i24 = 0; i24 < b12 - this.f6567i; i24++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                } else if (b12 < i7) {
                    for (int i25 = 0; i25 < this.f6567i - b12; i25++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                }
                this.f6567i = b12;
                return;
            }
            return;
        }
        int i26 = this.f6566h;
        if (b12 != i26) {
            if (b12 > i26) {
                for (int i27 = 0; i27 < b12 - this.f6566h; i27++) {
                    l0.b0.l0(7, 0);
                }
                l0.b0.l0(7, 1);
            } else if (b12 < i26) {
                for (int i28 = 0; i28 < this.f6566h - b12; i28++) {
                    l0.b0.l0(8, 0);
                }
                l0.b0.l0(8, 1);
            }
            this.f6566h = b12;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f6568j);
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
        if (i2 == 0) {
            z.k.s(227, 2, 61, iArr[0], iArr[1]);
        } else if (i2 == 1) {
            z.k.s(227, 4, 111, iArr[0], iArr[1], 255, 255);
        } else {
            if (i2 != 2) {
                return;
            }
            z.k.s(227, 2, 173, iArr[0], iArr[1]);
        }
    }
}
