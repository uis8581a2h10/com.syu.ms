package k0;

import android.net.ProxyProperties;
import android.opengl.GLES10;
import android.os.Process;
import android.os.SystemProperties;
import android.text.Spanned;

/* JADX INFO: loaded from: classes2.dex */
public class ke extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7138b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7141e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7144h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7147k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7150n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7139c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f7140d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 18}, new int[]{11, 13}, new int[]{19, 67}, new int[]{20, 68}, new int[]{21, 6}, new int[]{22, 21}, new int[]{64, 29}, new int[]{65, 6}, new int[]{66, 15}, new int[]{67, 63}, new int[]{68, 1}, new int[]{69, 58}, new int[]{70, 5}, new int[]{71, 12}, new int[]{72, 25}, new int[]{73, 5}, new int[]{74, 34}, new int[]{75, 35}, new int[]{76, 32}, new int[]{77, 33}, new int[]{78, 31}, new int[]{79, 30}, new int[]{84, 8}, new int[]{85, 7}, new int[]{86, 30}, new int[]{87, 31}, new int[]{88, 18}, new int[]{89, 24}, new int[]{90, 54}, new int[]{91, 2}, new int[]{92, 16}, new int[]{93, 5}, new int[]{94, 0}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7142f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f7143g = {new int[]{1, 7}, new int[]{2, 8}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 12}, new int[]{19, 4}, new int[]{20, 3}, new int[]{22, 3}, new int[]{80, 8}, new int[]{81, 7}, new int[]{94, 0}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7145i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[][] f7146j = {new int[]{1, 7}, new int[]{2, 8}, new int[]{7, 2}, new int[]{9, 18}, new int[]{6, 12}, new int[]{22, 6}};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7148l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[][] f7149m = {new int[]{1, 7}, new int[]{2, 8}, new int[]{6, 4}, new int[]{7, 2}, new int[]{9, 12}, new int[]{22, 3}};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7151o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int[][] f7152p = {new int[]{1, 5}, new int[]{2, 2}, new int[]{7, 7}, new int[]{4, 8}, new int[]{6, 12}, new int[]{9, 3}, new int[]{22, 4}, new int[]{8, 1}};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7153q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f7154r = new b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f7155s = new c();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f7156t = new d();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f7157u = new e();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Runnable f7158v = new f();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f7159w = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Runnable f7160x = new g();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public byte f7161y = 5;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Runnable f7162z = new h();
    public Runnable A = new i();
    public Runnable B = new j();
    public Runnable C = new a();
    public boolean D = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ke.this.D) {
                z.k.s(227, 144, 2, 56, 0);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.m();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ke.this.g3((byte) 2, u0.b.l3);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ke.this.g3((byte) 4, u0.b.m3);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ke.this.g3((byte) 3, u0.b.n3);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ke.this.j3(h0.c.f2498h);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z2;
            if (ke.this.f7159w.equals(h0.c.f2513q)) {
                z2 = false;
            } else {
                ke.this.f7159w = h0.c.f2513q;
                if (ke.this.f7159w == null) {
                    ke.this.f7159w = ProxyProperties.LOCAL_EXCL_LIST;
                }
                z2 = true;
            }
            if (z2) {
                ke keVar = ke.this;
                keVar.i3(keVar.f7159w);
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(ke.this.A);
            ke.this.f7161y = (byte) 5;
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ke keVar = ke.this;
            byte b2 = (byte) (keVar.f7161y - 1);
            keVar.f7161y = b2;
            if (b2 <= 0) {
                l0.b0.p0(keVar.A);
                ke.this.f7161y = (byte) 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                switch (pt.f9195c) {
                    case 22:
                    case 26:
                        z.k.s(227, 131, 1, 0);
                        break;
                    case 23:
                    case 27:
                        z.k.s(227, 131, 1, 1);
                        break;
                    case 24:
                    case 28:
                        z.k.s(227, 131, 1, 2);
                        break;
                    case 25:
                    case 29:
                        z.k.s(227, 131, 1, 4);
                        break;
                    case 30:
                        z.k.s(227, 131, 1, 5);
                        break;
                }
            }
            z.k.s(227, 144, 2, 48, 0);
            z.k.s(227, 144, 2, 39, 0);
            z.k.s(227, 144, 2, 23, 0);
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1) {
                z.k.s(227, 144, 2, 41, 0);
            }
        }
    }

    public static String h3(String str) {
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length);
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\\') {
                i2 = i3 + 1;
                char cCharAt2 = str.charAt(i3);
                if (cCharAt2 == 'u') {
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < 4) {
                        int i6 = i2 + 1;
                        char cCharAt3 = str.charAt(i2);
                        switch (cCharAt3) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                i5 = ((i5 << 4) + cCharAt3) - 48;
                                break;
                            default:
                                switch (cCharAt3) {
                                    case 'A':
                                    case 'B':
                                    case 'C':
                                    case 'D':
                                    case 'E':
                                    case 'F':
                                        i5 = (((i5 << 4) + 10) + cCharAt3) - 65;
                                        break;
                                    default:
                                        switch (cCharAt3) {
                                            case 'a':
                                            case 'b':
                                            case 'c':
                                            case 'd':
                                            case 'e':
                                            case 'f':
                                                i5 = (((i5 << 4) + 10) + cCharAt3) - 97;
                                                break;
                                            default:
                                                throw new IllegalArgumentException("Malformed   \\uxxxx   encoding.");
                                        }
                                        break;
                                }
                                break;
                        }
                        i4++;
                        i2 = i6;
                    }
                    stringBuffer.append((char) i5);
                } else {
                    if (cCharAt2 == 't') {
                        cCharAt2 = '\t';
                    } else if (cCharAt2 == 'r') {
                        cCharAt2 = '\r';
                    } else if (cCharAt2 == 'n') {
                        cCharAt2 = '\n';
                    } else if (cCharAt2 == 'f') {
                        cCharAt2 = '\f';
                    }
                    stringBuffer.append(cCharAt2);
                }
            } else {
                stringBuffer.append(cCharAt);
                i2 = i3;
            }
        }
        return stringBuffer.toString();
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
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        u0.c.f17381m.a(this.f7162z, 1);
        st.z(this.B);
        st.z(this.C);
        l0.b0.b(this.f7154r);
        h0.d.f2525c.a(this.f7158v, 1);
        h0.d.f2527e.a(this.f7160x, 1);
        u0.c.f17383o.a(this.f7155s, 1);
        u0.c.f17384p.a(this.f7156t, 1);
        u0.c.f17385q.a(this.f7157u, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        int[][] iArr3;
        int[][] iArr4;
        int[][] iArr5;
        int i4;
        int[][] iArr6;
        int i5;
        int i6;
        int i7;
        byte b2 = bArr[i2];
        if (b2 == -108) {
            if (pt.a()) {
                if ((bArr[i2 + 2] & 1) == 1) {
                    st.a(1);
                } else {
                    st.a(0);
                }
            }
            byte b3 = bArr[i2 + 3];
            if (b3 == 1) {
                u0.d.I3(23, 1);
                st.z0(Process.MEDIA_UID, 1);
            }
            if (b3 == 2) {
                u0.d.I3(23, 0);
                st.z0(Process.MEDIA_UID, 0);
                return;
            } else if (b3 == 3) {
                u0.d.I3(23, 0);
                st.z0(Process.MEDIA_UID, 3);
                return;
            } else {
                if (b3 != 4) {
                    return;
                }
                u0.d.I3(23, 0);
                st.z0(Process.MEDIA_UID, 2);
                return;
            }
        }
        if (b2 == 23) {
            st.z0(155, bArr[i2 + 3] & 255);
            st.z0(156, bArr[i2 + 4] & 255);
            st.z0(157, bArr[i2 + 5] & 255);
            st.z0(158, bArr[i2 + 6] & 255);
            st.z0(159, bArr[i2 + 7] & 255);
            int i8 = i2 + 9;
            st.z0(160, (bArr[i8] >> 7) & 1);
            st.z0(161, (bArr[i8] >> 4) & 3);
            return;
        }
        if (b2 == 39) {
            if (pt.a()) {
                int i9 = pt.f9195c;
                if (i9 == 12 || i9 == 16 || i9 == 17 || i9 == 20 || i9 == 22 || i9 == 23 || i9 == 24 || i9 == 25 || i9 == 26 || i9 == 27 || i9 == 28 || i9 == 29 || i9 == 30) {
                    int i10 = bArr[i2 + 2] & 255;
                    if (i10 == 0) {
                        u0.d.A3(0);
                        return;
                    } else {
                        u0.d.A3((i10 * 5) + 605);
                        return;
                    }
                }
                int i11 = bArr[i2 + 2] & 255;
                int i12 = (i11 >> 7) & 1;
                int i13 = i11 & 127;
                if (i12 == 0) {
                    u0.d.A3((i13 * 5) + 1000);
                    return;
                } else {
                    u0.d.A3(1000 - (i13 * 5));
                    return;
                }
            }
            return;
        }
        if (b2 == 41) {
            if (pt.f9195c == 13) {
                return;
            }
            st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, true, GLES10.GL_CLEAR);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 51) {
            int i14 = pt.f9195c;
            if (i14 != 12 && i14 != 16 && i14 != 17 && i14 != 22 && i14 != 23 && i14 != 24 && i14 != 25 && i14 != 26 && i14 != 27 && i14 != 28 && i14 != 29 && i14 != 30) {
                st.z0(105, bArr[i2 + 2] & 255);
                return;
            }
            st.z0(101, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(104, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(102, (bArr[i2 + 8] & 255) | ((bArr[i2 + 6] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 7] << 8) & 65280));
            return;
        }
        if (b2 == 56) {
            int i15 = i2 + 2;
            st.z0(99, (bArr[i15] >> 3) & 1);
            st.z0(100, (bArr[i15] >> 0) & 3);
            st.z0(101, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 4] & 255));
            st.z0(102, ((bArr[i2 + 5] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(103, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 9] & 255));
            st.z0(104, (bArr[i2 + 11] & 255) | ((bArr[i2 + 10] << 8) & 65280));
            return;
        }
        if (b2 == 64) {
            st.z0(109, bArr[i2 + 2] & 255);
            int i16 = i2 + 3;
            st.z0(110, (bArr[i16] >> 6) & 3);
            st.z0(111, (bArr[i16] >> 5) & 1);
            st.z0(112, (bArr[i16] >> 4) & 1);
            st.z0(113, (bArr[i16] >> 3) & 1);
            st.z0(114, (bArr[i16] >> 2) & 1);
            st.z0(115, (bArr[i16] >> 1) & 1);
            st.z0(135, (bArr[i16] >> 0) & 1);
            int i17 = i2 + 4;
            st.z0(116, (bArr[i17] >> 6) & 3);
            st.z0(117, (bArr[i17] >> 4) & 3);
            st.z0(118, (bArr[i17] >> 3) & 1);
            st.z0(119, (bArr[i17] >> 2) & 1);
            st.z0(120, (bArr[i17] >> 1) & 1);
            st.z0(121, (bArr[i17] >> 0) & 1);
            int i18 = i2 + 5;
            st.z0(122, (bArr[i18] >> 7) & 1);
            st.z0(123, (bArr[i18] >> 6) & 1);
            st.z0(136, (bArr[i18] >> 5) & 1);
            st.z0(137, (bArr[i18] >> 4) & 1);
            st.z0(138, (bArr[i18] >> 3) & 1);
            st.z0(124, (bArr[i18] >> 2) & 1);
            st.z0(125, (bArr[i18] >> 1) & 1);
            st.z0(126, (bArr[i18] >> 0) & 1);
            int i19 = i2 + 6;
            st.z0(127, (bArr[i19] >> 7) & 1);
            st.z0(128, (bArr[i19] >> 6) & 1);
            st.z0(129, (bArr[i19] >> 5) & 1);
            st.z0(130, (bArr[i19] >> 4) & 1);
            st.z0(139, (bArr[i19] >> 2) & 3);
            st.z0(140, (bArr[i19] >> 1) & 1);
            st.z0(141, (bArr[i19] >> 0) & 1);
            int i20 = i2 + 7;
            st.z0(131, (bArr[i20] >> 7) & 1);
            st.z0(132, (bArr[i20] >> 6) & 1);
            st.z0(133, (bArr[i20] >> 5) & 1);
            st.z0(142, (bArr[i20] >> 4) & 1);
            st.z0(143, (bArr[i20] >> 1) & 3);
            st.z0(134, (bArr[i20] >> 0) & 1);
            return;
        }
        if (b2 == 72) {
            st.z0(166, bArr[i2 + 2] & 255);
            st.z0(167, bArr[i2 + 4] & 255);
            st.z0(168, bArr[i2 + 5] & 255);
            st.z0(169, bArr[i2 + 6] & 255);
            st.z0(170, bArr[i2 + 7] & 255);
            st.z0(171, bArr[i2 + 8] & 255);
            return;
        }
        if (b2 == 96) {
            st.z0(144, bArr[i2 + 2] & 255);
            int i21 = i2 + 3;
            st.z0(145, (bArr[i21] >> 6) & 3);
            st.z0(146, (bArr[i21] >> 4) & 3);
            st.z0(147, (bArr[i21] >> 2) & 3);
            st.z0(148, (bArr[i21] >> 0) & 3);
            int i22 = i2 + 4;
            st.z0(149, (bArr[i22] >> 4) & 15);
            st.z0(150, (bArr[i22] >> 3) & 1);
            st.z0(151, (bArr[i22] >> 2) & 1);
            st.z0(152, (bArr[i22] >> 1) & 1);
            st.z0(153, bArr[i2 + 5] & 255);
            st.z0(154, (bArr[i2 + 6] >> 6) & 3);
            return;
        }
        if (b2 == 97) {
            int i23 = i2 + 2;
            st.z0(162, (bArr[i23] >> 4) & 15);
            st.z0(163, (bArr[i23] >> 0) & 15);
            st.z0(164, (bArr[i2 + 3] >> 0) & 255);
            st.z0(165, (bArr[i2 + 4] >> 7) & 1);
            return;
        }
        switch (b2) {
            case 32:
                if (pt.a()) {
                    byte b4 = bArr[i2 + 2];
                    byte b5 = bArr[i2 + 3];
                    int i24 = pt.f9195c;
                    if (i24 != 12) {
                        if (i24 != 31) {
                            switch (i24) {
                                case 14:
                                    break;
                                case 15:
                                    this.f7145i = b4 & 255;
                                    int i25 = 0;
                                    while (true) {
                                        iArr3 = this.f7146j;
                                        if (i25 < iArr3.length) {
                                            int i26 = this.f7145i;
                                            if (i26 != iArr3[i25][0]) {
                                                i25++;
                                            } else if (i26 != 0) {
                                                this.f7144h = i25;
                                            }
                                        }
                                    }
                                    int i27 = b5 & 255;
                                    if (i27 == 1) {
                                        if (i25 < iArr3.length) {
                                            l0.b0.l0(iArr3[i25][1], 0);
                                        }
                                    } else if (i27 == 0) {
                                        int i28 = this.f7144h;
                                        if (i28 < iArr3.length && i28 != 255) {
                                            l0.b0.l0(iArr3[i28][1], 1);
                                        }
                                        this.f7144h = 255;
                                    }
                                    break;
                                case 16:
                                case 17:
                                    break;
                                case 18:
                                    this.f7148l = b4 & 255;
                                    int i29 = 0;
                                    while (true) {
                                        iArr4 = this.f7149m;
                                        if (i29 < iArr4.length) {
                                            int i30 = this.f7148l;
                                            if (i30 != iArr4[i29][0]) {
                                                i29++;
                                            } else if (i30 != 0) {
                                                this.f7147k = i29;
                                            }
                                        }
                                    }
                                    int i31 = b5 & 255;
                                    if (i31 == 1) {
                                        if (i29 < iArr4.length) {
                                            l0.b0.l0(iArr4[i29][1], 0);
                                        }
                                    } else if (i31 == 0) {
                                        int i32 = this.f7147k;
                                        if (i32 < iArr4.length && i32 != 255) {
                                            l0.b0.l0(iArr4[i32][1], 1);
                                        }
                                        this.f7147k = 255;
                                    }
                                    break;
                                case 19:
                                    this.f7151o = b4 & 255;
                                    int i33 = 0;
                                    while (true) {
                                        iArr5 = this.f7152p;
                                        if (i33 < iArr5.length) {
                                            int i34 = this.f7151o;
                                            if (i34 != iArr5[i33][0]) {
                                                i33++;
                                            } else if (i34 != 0) {
                                                this.f7150n = i33;
                                            }
                                        }
                                    }
                                    int i35 = b5 & 255;
                                    if (i35 == 1) {
                                        if (i33 < iArr5.length) {
                                            l0.b0.l0(iArr5[i33][1], 0);
                                        }
                                    } else if (i35 == 0) {
                                        if (this.f7147k < iArr5.length && (i4 = this.f7150n) != 255) {
                                            l0.b0.l0(iArr5[i4][1], 1);
                                        }
                                        this.f7150n = 255;
                                    }
                                    break;
                                default:
                                    this.f7139c = b4 & 255;
                                    int i36 = 0;
                                    while (true) {
                                        iArr6 = this.f7140d;
                                        if (i36 < iArr6.length) {
                                            int i37 = this.f7139c;
                                            if (i37 != iArr6[i36][0]) {
                                                i36++;
                                            } else if (i37 != 0) {
                                                this.f7138b = i36;
                                            }
                                        }
                                    }
                                    int i38 = this.f7139c;
                                    if (i38 == 3) {
                                        for (int i39 = 0; i39 < (b5 & 255); i39++) {
                                            l0.b0.l0(4, 0);
                                            l0.b0.l0(4, 1);
                                        }
                                    } else if (i38 == 4) {
                                        for (int i40 = 0; i40 < (b5 & 255); i40++) {
                                            l0.b0.l0(3, 0);
                                            l0.b0.l0(3, 1);
                                        }
                                    } else if (i38 != 6) {
                                        if (i38 == 9 || i38 == 10) {
                                            if ((b5 & 255) == 1) {
                                                int i41 = h0.c.E;
                                                if (i41 == 3 || i41 == 5) {
                                                    l0.b0.l0(26, 0);
                                                    l0.b0.l0(26, 1);
                                                } else {
                                                    l0.b0.l0(18, 0);
                                                    l0.b0.l0(18, 1);
                                                }
                                            }
                                        } else if (i38 == 78) {
                                            for (int i42 = 0; i42 < (b5 & 255); i42++) {
                                                l0.b0.l0(31, 0);
                                                l0.b0.l0(31, 1);
                                            }
                                        } else if (i38 != 79) {
                                            int i43 = b5 & 255;
                                            if (i43 == 1) {
                                                if (i36 < iArr6.length) {
                                                    l0.b0.l0(iArr6[i36][1], 0);
                                                }
                                            } else if (i43 == 0) {
                                                int i44 = this.f7138b;
                                                if (i44 < iArr6.length && i44 != 255) {
                                                    l0.b0.l0(iArr6[i44][1], 1);
                                                }
                                                this.f7138b = 255;
                                            }
                                        } else {
                                            for (int i45 = 0; i45 < (b5 & 255); i45++) {
                                                l0.b0.l0(30, 0);
                                                l0.b0.l0(30, 1);
                                            }
                                        }
                                    } else if ((b5 & 255) == 1) {
                                        int i46 = h0.c.E;
                                        if (i46 != 3) {
                                            if (i46 == 4) {
                                                l0.b0.l0(18, 0);
                                                l0.b0.l0(18, 1);
                                            } else if (i46 != 5) {
                                                l0.b0.l0(12, 0);
                                                l0.b0.l0(12, 1);
                                            }
                                        }
                                        l0.b0.l0(26, 0);
                                        l0.b0.l0(26, 1);
                                    }
                                    break;
                            }
                        }
                        this.f7142f = b4 & 255;
                        int i47 = 0;
                        while (true) {
                            iArr2 = this.f7143g;
                            if (i47 < iArr2.length) {
                                int i48 = this.f7142f;
                                if (i48 != iArr2[i47][0]) {
                                    i47++;
                                } else if (i48 != 0) {
                                    this.f7141e = i47;
                                }
                            }
                        }
                        int i49 = this.f7142f;
                        if (i49 != 6) {
                            if (i49 != 9) {
                                if (i49 != 22) {
                                    if (i49 == 80) {
                                        for (int i50 = 0; i50 < (b5 & 255); i50++) {
                                            l0.b0.l0(8, 0);
                                            l0.b0.l0(8, 1);
                                        }
                                    } else if (i49 != 81) {
                                        int i51 = b5 & 255;
                                        if (i51 == 1) {
                                            if (i47 < iArr2.length) {
                                                l0.b0.l0(iArr2[i47][1], 0);
                                            }
                                        } else if (i51 == 0) {
                                            int i52 = this.f7141e;
                                            if (i52 < iArr2.length && i52 != 255) {
                                                l0.b0.l0(iArr2[i52][1], 1);
                                            }
                                            this.f7141e = 255;
                                        }
                                    } else {
                                        for (int i53 = 0; i53 < (b5 & 255); i53++) {
                                            l0.b0.l0(7, 0);
                                            l0.b0.l0(7, 1);
                                        }
                                    }
                                } else if ((b5 & 255) == 1) {
                                    int i54 = h0.c.E;
                                    if (i54 == 3 || i54 == 4 || i54 == 5) {
                                        l0.b0.l0(26, 0);
                                        l0.b0.l0(26, 1);
                                    } else {
                                        l0.b0.l0(3, 0);
                                        l0.b0.l0(3, 1);
                                    }
                                }
                            } else if ((b5 & 255) == 1) {
                                if (pt.f9195c == 14) {
                                    l0.b0.l0(12, 0);
                                    l0.b0.l0(12, 1);
                                } else {
                                    int i55 = h0.c.E;
                                    if (i55 != 3) {
                                        if (i55 == 4) {
                                            l0.b0.l0(18, 0);
                                            l0.b0.l0(18, 1);
                                        } else if (i55 != 5) {
                                            l0.b0.l0(18, 0);
                                            l0.b0.l0(18, 1);
                                        }
                                    }
                                    l0.b0.l0(26, 0);
                                    l0.b0.l0(26, 1);
                                }
                            }
                        } else if ((b5 & 255) == 1) {
                            if (pt.f9195c == 31) {
                                l0.b0.l0(12, 0);
                                l0.b0.l0(12, 1);
                            } else if (h0.c.E != 4) {
                                l0.b0.l0(4, 0);
                                l0.b0.l0(4, 1);
                            } else {
                                l0.b0.l0(18, 0);
                                l0.b0.l0(18, 1);
                            }
                        }
                    }
                    this.f7139c = b4 & 255;
                    int i56 = 0;
                    while (true) {
                        iArr = this.f7140d;
                        if (i56 < iArr.length) {
                            int i57 = this.f7139c;
                            if (i57 != iArr[i56][0]) {
                                i56++;
                            } else if (i57 != 0) {
                                this.f7138b = i56;
                            }
                        }
                    }
                    int i58 = this.f7139c;
                    if (i58 == 3) {
                        for (int i59 = 0; i59 < (b5 & 255); i59++) {
                            if (u0.b.D != 1) {
                                l0.b0.l0(35, 0);
                                l0.b0.l0(35, 1);
                            } else {
                                l0.b0.l0(67, 0);
                                l0.b0.l0(67, 1);
                            }
                        }
                    } else if (i58 == 4) {
                        for (int i60 = 0; i60 < (b5 & 255); i60++) {
                            if (u0.b.D != 1) {
                                l0.b0.l0(34, 0);
                                l0.b0.l0(34, 1);
                            } else {
                                l0.b0.l0(68, 0);
                                l0.b0.l0(68, 1);
                            }
                        }
                    } else if (i58 == 6) {
                        if ((b5 & 255) == 1) {
                            int i61 = h0.c.E;
                            if (i61 != 3) {
                                if (i61 == 4) {
                                    l0.b0.l0(18, 0);
                                    l0.b0.l0(18, 1);
                                } else if (i61 != 5) {
                                    l0.b0.l0(12, 0);
                                    l0.b0.l0(12, 1);
                                }
                            }
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                        }
                        break;
                    } else if (i58 != 9 && i58 != 10) {
                        int i62 = b5 & 255;
                        if (i62 == 1) {
                            if (i56 < iArr.length) {
                                l0.b0.l0(iArr[i56][1], 0);
                            }
                        } else if (i62 == 0) {
                            int i63 = this.f7138b;
                            if (i63 < iArr.length && i63 != 255) {
                                l0.b0.l0(iArr[i63][1], 1);
                            }
                            this.f7138b = 255;
                        }
                    } else if ((b5 & 255) == 1) {
                        int i64 = h0.c.E;
                        if (i64 == 3 || i64 == 5) {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                        } else {
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                        }
                    }
                }
                break;
            case 33:
                int i65 = bArr[i2 + 2] & 255;
                int i66 = bArr[i2 + 3] & 255;
                int i67 = i2 + 4;
                int i68 = bArr[i67] & 255;
                int i69 = i2 + 5;
                int i70 = bArr[i69] & 255;
                int i71 = bArr[i2 + 6] & 255;
                st.z0(10, (i65 >> 7) & 1);
                st.z0(11, (i65 >> 6) & 1);
                st.z0(12, (i65 >> 5) & 1);
                st.z0(13, (i65 >> 3) & 1);
                st.z0(14, (i65 >> 2) & 1);
                st.z0(65, (i65 >> 1) & 1);
                st.z0(18, (i66 >> 7) & 1);
                st.z0(19, (i66 >> 6) & 1);
                st.z0(20, (i66 >> 5) & 1);
                st.z0(21, i66 & 15);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i68 = bArr[i69] & 255;
                    i70 = bArr[i67] & 255;
                }
                int i72 = i68 & 255;
                if (i72 == 0) {
                    st.z0(27, -2);
                } else if (i72 != 255) {
                    st.z0(27, i72);
                } else {
                    st.z0(27, -3);
                }
                int i73 = i70 & 255;
                if (i73 == 0) {
                    st.z0(28, -2);
                } else if (i73 != 255) {
                    st.z0(28, i73);
                } else {
                    st.z0(28, -3);
                }
                int i74 = (i71 >> 2) & 3;
                if (i74 == 0) {
                    i5 = 0;
                    i6 = 0;
                    i7 = 1;
                } else if (i74 == 1) {
                    i5 = 0;
                    i7 = 0;
                    i6 = 1;
                } else if (i74 != 2) {
                    i5 = 0;
                    i7 = 0;
                    i6 = 0;
                } else {
                    i7 = 0;
                    i6 = 0;
                    i5 = 1;
                }
                st.z0(70, i5);
                st.z0(71, i7);
                st.z0(34, i6);
                st.z0(16, (i71 >> 6) & 1);
                st.z0(54, (i71 >> 1) & 1);
                break;
            case 34:
                u0.d.R2(l0.c0.l1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.l1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.l1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.l1(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i75 = i2 + 2;
                int i76 = bArr[i75] & 255;
                int i77 = i2 + 3;
                int i78 = bArr[i77] & 255;
                int i79 = i2 + 4;
                int i80 = bArr[i79] & 255;
                int i81 = i2 + 5;
                int i82 = bArr[i81] & 255;
                if (i76 == 0 && i78 == 0 && i80 == 0 && i82 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i76 || l0.c0.f13058h != i78 || l0.c0.f13059i != i80 || l0.c0.f13060j != i82) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i76;
                l0.c0.f13058h = i78;
                l0.c0.f13059i = i80;
                l0.c0.f13060j = i82;
                u0.d.D2(l0.c0.l1(bArr[i75] & 255));
                u0.d.E2(l0.c0.l1(bArr[i77] & 255));
                u0.d.F2(l0.c0.l1(bArr[i79] & 255));
                u0.d.G2(l0.c0.l1(bArr[i81] & 255));
                break;
            case 36:
                int i83 = bArr[i2 + 2] & 255;
                if ((i83 & 1) == 1) {
                    if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                        st.z0(1, (i83 >> 7) & 1);
                        st.z0(2, (i83 >> 6) & 1);
                    } else {
                        st.z0(1, (i83 >> 6) & 1);
                        st.z0(2, (i83 >> 7) & 1);
                    }
                    st.z0(4, (i83 >> 5) & 1);
                    st.z0(3, (i83 >> 4) & 1);
                    st.z0(5, (i83 >> 3) & 1);
                    st.z0(0, (i83 >> 2) & 1);
                }
                break;
            case 37:
                st.z0(106, ((bArr[i2 + 2] & 255) >> 1) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        l0.b0.p0(this.f7154r);
        st.q0(this.B);
        st.q0(this.C);
        u0.c.f17381m.d(this.f7162z);
        l0.b0.p0(this.A);
        h0.d.f2525c.d(this.f7158v);
        h0.d.f2527e.d(this.f7160x);
        u0.c.f17383o.d(this.f7155s);
        u0.c.f17384p.d(this.f7156t);
        u0.c.f17385q.d(this.f7157u);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 172) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (st.m0(iArr, 2)) {
                z.k.s(227, 198, 3, iArr[0], iArr[1], 0);
                return;
            }
            return;
        }
        if (i2 == 1) {
            if (iArr[0] == 1) {
                this.D = true;
                return;
            } else {
                this.D = false;
                return;
            }
        }
        if (i2 == 2) {
            if (st.m0(iArr, 2)) {
                z.k.s(227, 144, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 3) {
            if (st.m0(iArr, 2)) {
                z.k.s(227, 132, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 4) {
            if (st.m0(iArr, 2)) {
                z.k.s(227, 130, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 1005 && iArr != null && iArr.length > 0) {
            int i3 = iArr[0];
            if (i3 == 0) {
                st.z0(Process.MEDIA_UID, 0);
                z.k.s(227, 198, 3, 4, 2, 0);
                return;
            }
            if (i3 == 1) {
                st.z0(Process.MEDIA_UID, 1);
                z.k.s(227, 198, 3, 4, 1, 0);
            } else if (i3 == 2) {
                st.z0(Process.MEDIA_UID, 2);
                z.k.s(227, 198, 3, 4, 4, 0);
            } else {
                if (i3 != 3) {
                    return;
                }
                st.z0(Process.MEDIA_UID, 3);
                z.k.s(227, 198, 3, 4, 3, 0);
            }
        }
    }

    public final void g3(byte b2, String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int[] iArr = new int[37];
        iArr[0] = 227;
        iArr[1] = 203;
        iArr[2] = 34;
        iArr[3] = b2;
        iArr[4] = 2;
        int length = str.length() <= 15 ? str.length() : 15;
        for (int i2 = 0; i2 < length; i2++) {
            int iCodePointAt = str.codePointAt(i2);
            int i3 = i2 << 1;
            iArr[i3 + 6] = (iCodePointAt >> 8) & 255;
            iArr[i3 + 5] = iCodePointAt & 255;
        }
        z.k.s(iArr);
    }

    public final void i3(String str) {
        try {
            String strH3 = h3(str);
            if (strH3 == null) {
                return;
            }
            int length = strH3.length() <= 15 ? strH3.length() : 15;
            int[] iArr = new int[38];
            iArr[0] = -29;
            iArr[1] = -53;
            iArr[2] = 34;
            iArr[3] = 5;
            iArr[4] = 3;
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i2 << 1;
                iArr[i3 + 5] = (byte) (strH3.charAt(i2) & 255);
                iArr[i3 + 6] = (byte) ((strH3.charAt(i2) >> '\b') & 255);
            }
            z.k.s(iArr);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void j3(String str) {
        if (str == null) {
            return;
        }
        int length = str.length() <= 33 ? str.length() : 33;
        int[] iArr = new int[37];
        iArr[0] = -29;
        iArr[1] = -53;
        iArr[2] = 34;
        iArr[3] = 1;
        iArr[4] = 1;
        int i2 = length + 5;
        for (int i3 = 5; i3 < i2; i3++) {
            iArr[i3] = (byte) (str.charAt(i3 - 5) & 255);
        }
        iArr[i2] = -1;
        z.k.s(iArr);
    }
}
