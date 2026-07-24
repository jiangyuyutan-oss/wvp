// 
// Decompiled by Procyon v0.6-prerelease
// 

package javazoom.jl.decoder;

import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.lang.reflect.Array;
import java.io.InvalidObjectException;
import java.io.InputStream;
import java.io.IOException;

public final class SynthesisFilter
{
    private float[] v1;
    private float[] v2;
    private float[] actual_v;
    private int actual_write_pos;
    private float[] samples;
    private int channel;
    private float scalefactor;
    private float[] _tmpOut;
    private static final double MY_PI = 3.141592653589793;
    private static final float cos1_64;
    private static final float cos3_64;
    private static final float cos5_64;
    private static final float cos7_64;
    private static final float cos9_64;
    private static final float cos11_64;
    private static final float cos13_64;
    private static final float cos15_64;
    private static final float cos17_64;
    private static final float cos19_64;
    private static final float cos21_64;
    private static final float cos23_64;
    private static final float cos25_64;
    private static final float cos27_64;
    private static final float cos29_64;
    private static final float cos31_64;
    private static final float cos1_32;
    private static final float cos3_32;
    private static final float cos5_32;
    private static final float cos7_32;
    private static final float cos9_32;
    private static final float cos11_32;
    private static final float cos13_32;
    private static final float cos15_32;
    private static final float cos1_16;
    private static final float cos3_16;
    private static final float cos5_16;
    private static final float cos7_16;
    private static final float cos1_8;
    private static final float cos3_8;
    private static final float cos1_4;
    private static float[] d;
    private static float[][] d16;
    
    public SynthesisFilter(final int channelnumber, final float factor, final float[] eq0) {
        this._tmpOut = new float[32];
        if (SynthesisFilter.d == null) {
            SynthesisFilter.d = load_d();
            SynthesisFilter.d16 = splitArray(SynthesisFilter.d, 16);
        }
        this.v1 = new float[512];
        this.v2 = new float[512];
        this.samples = new float[32];
        this.channel = channelnumber;
        this.scalefactor = factor;
        this.reset();
    }
    
    public void reset() {
        for (int p = 0; p < 512; ++p) {
            this.v1[p] = (this.v2[p] = 0.0f);
        }
        for (int p2 = 0; p2 < 32; ++p2) {
            this.samples[p2] = 0.0f;
        }
        this.actual_v = this.v1;
        this.actual_write_pos = 15;
    }
    
    public void input_sample(final float sample, final int subbandnumber) {
        this.samples[subbandnumber] = sample;
    }
    
    public void input_samples(final float[] s) {
        for (int i = 31; i >= 0; --i) {
            this.samples[i] = s[i];
        }
    }
    
    private void compute_new_v() {
        final float[] s = this.samples;
        final float s2 = s[0];
        final float s3 = s[1];
        final float s4 = s[2];
        final float s5 = s[3];
        final float s6 = s[4];
        final float s7 = s[5];
        final float s8 = s[6];
        final float s9 = s[7];
        final float s10 = s[8];
        final float s11 = s[9];
        final float s12 = s[10];
        final float s13 = s[11];
        final float s14 = s[12];
        final float s15 = s[13];
        final float s16 = s[14];
        final float s17 = s[15];
        final float s18 = s[16];
        final float s19 = s[17];
        final float s20 = s[18];
        final float s21 = s[19];
        final float s22 = s[20];
        final float s23 = s[21];
        final float s24 = s[22];
        final float s25 = s[23];
        final float s26 = s[24];
        final float s27 = s[25];
        final float s28 = s[26];
        final float s29 = s[27];
        final float s30 = s[28];
        final float s31 = s[29];
        final float s32 = s[30];
        final float s33 = s[31];
        float p0 = s2 + s33;
        float p2 = s3 + s32;
        float p3 = s4 + s31;
        float p4 = s5 + s30;
        float p5 = s6 + s29;
        float p6 = s7 + s28;
        float p7 = s8 + s27;
        float p8 = s9 + s26;
        float p9 = s10 + s25;
        float p10 = s11 + s24;
        float p11 = s12 + s23;
        float p12 = s13 + s22;
        float p13 = s14 + s21;
        float p14 = s15 + s20;
        float p15 = s16 + s19;
        float p16 = s17 + s18;
        float pp0 = p0 + p16;
        float pp2 = p2 + p15;
        float pp3 = p3 + p14;
        float pp4 = p4 + p13;
        float pp5 = p5 + p12;
        float pp6 = p6 + p11;
        float pp7 = p7 + p10;
        float pp8 = p8 + p9;
        float pp9 = (p0 - p16) * SynthesisFilter.cos1_32;
        float pp10 = (p2 - p15) * SynthesisFilter.cos3_32;
        float pp11 = (p3 - p14) * SynthesisFilter.cos5_32;
        float pp12 = (p4 - p13) * SynthesisFilter.cos7_32;
        float pp13 = (p5 - p12) * SynthesisFilter.cos9_32;
        float pp14 = (p6 - p11) * SynthesisFilter.cos11_32;
        float pp15 = (p7 - p10) * SynthesisFilter.cos13_32;
        float pp16 = (p8 - p9) * SynthesisFilter.cos15_32;
        p0 = pp0 + pp8;
        p2 = pp2 + pp7;
        p3 = pp3 + pp6;
        p4 = pp4 + pp5;
        p5 = (pp0 - pp8) * SynthesisFilter.cos1_16;
        p6 = (pp2 - pp7) * SynthesisFilter.cos3_16;
        p7 = (pp3 - pp6) * SynthesisFilter.cos5_16;
        p8 = (pp4 - pp5) * SynthesisFilter.cos7_16;
        p9 = pp9 + pp16;
        p10 = pp10 + pp15;
        p11 = pp11 + pp14;
        p12 = pp12 + pp13;
        p13 = (pp9 - pp16) * SynthesisFilter.cos1_16;
        p14 = (pp10 - pp15) * SynthesisFilter.cos3_16;
        p15 = (pp11 - pp14) * SynthesisFilter.cos5_16;
        p16 = (pp12 - pp13) * SynthesisFilter.cos7_16;
        pp0 = p0 + p4;
        pp2 = p2 + p3;
        pp3 = (p0 - p4) * SynthesisFilter.cos1_8;
        pp4 = (p2 - p3) * SynthesisFilter.cos3_8;
        pp5 = p5 + p8;
        pp6 = p6 + p7;
        pp7 = (p5 - p8) * SynthesisFilter.cos1_8;
        pp8 = (p6 - p7) * SynthesisFilter.cos3_8;
        pp9 = p9 + p12;
        pp10 = p10 + p11;
        pp11 = (p9 - p12) * SynthesisFilter.cos1_8;
        pp12 = (p10 - p11) * SynthesisFilter.cos3_8;
        pp13 = p13 + p16;
        pp14 = p14 + p15;
        pp15 = (p13 - p16) * SynthesisFilter.cos1_8;
        pp16 = (p14 - p15) * SynthesisFilter.cos3_8;
        p0 = pp0 + pp2;
        p2 = (pp0 - pp2) * SynthesisFilter.cos1_4;
        p3 = pp3 + pp4;
        p4 = (pp3 - pp4) * SynthesisFilter.cos1_4;
        p5 = pp5 + pp6;
        p6 = (pp5 - pp6) * SynthesisFilter.cos1_4;
        p7 = pp7 + pp8;
        p8 = (pp7 - pp8) * SynthesisFilter.cos1_4;
        p9 = pp9 + pp10;
        p10 = (pp9 - pp10) * SynthesisFilter.cos1_4;
        p11 = pp11 + pp12;
        p12 = (pp11 - pp12) * SynthesisFilter.cos1_4;
        p13 = pp13 + pp14;
        p14 = (pp13 - pp14) * SynthesisFilter.cos1_4;
        p15 = pp15 + pp16;
        p16 = (pp15 - pp16) * SynthesisFilter.cos1_4;
        final float new_v21;
        final float new_v20;
        final float new_v19 = -(new_v20 = (new_v21 = p8) + p6) - p7;
        final float new_v22 = -p7 - p8 - p5;
        final float new_v25;
        final float new_v24;
        final float new_v23 = (new_v24 = (new_v25 = p16) + p12) + p14;
        final float new_v27;
        final float new_v26 = -(new_v27 = p16 + p14 + p10) - p15;
        float tmp1;
        final float new_v28 = (tmp1 = -p15 - p16 - p11 - p12) - p14;
        final float new_v29 = -p15 - p16 - p13 - p9;
        final float new_v30 = tmp1 - p13;
        final float new_v31 = -p0;
        final float new_v32 = p2;
        final float new_v34;
        final float new_v33 = -(new_v34 = p4) - p3;
        p0 = (s2 - s33) * SynthesisFilter.cos1_64;
        p2 = (s3 - s32) * SynthesisFilter.cos3_64;
        p3 = (s4 - s31) * SynthesisFilter.cos5_64;
        p4 = (s5 - s30) * SynthesisFilter.cos7_64;
        p5 = (s6 - s29) * SynthesisFilter.cos9_64;
        p6 = (s7 - s28) * SynthesisFilter.cos11_64;
        p7 = (s8 - s27) * SynthesisFilter.cos13_64;
        p8 = (s9 - s26) * SynthesisFilter.cos15_64;
        p9 = (s10 - s25) * SynthesisFilter.cos17_64;
        p10 = (s11 - s24) * SynthesisFilter.cos19_64;
        p11 = (s12 - s23) * SynthesisFilter.cos21_64;
        p12 = (s13 - s22) * SynthesisFilter.cos23_64;
        p13 = (s14 - s21) * SynthesisFilter.cos25_64;
        p14 = (s15 - s20) * SynthesisFilter.cos27_64;
        p15 = (s16 - s19) * SynthesisFilter.cos29_64;
        p16 = (s17 - s18) * SynthesisFilter.cos31_64;
        pp0 = p0 + p16;
        pp2 = p2 + p15;
        pp3 = p3 + p14;
        pp4 = p4 + p13;
        pp5 = p5 + p12;
        pp6 = p6 + p11;
        pp7 = p7 + p10;
        pp8 = p8 + p9;
        pp9 = (p0 - p16) * SynthesisFilter.cos1_32;
        pp10 = (p2 - p15) * SynthesisFilter.cos3_32;
        pp11 = (p3 - p14) * SynthesisFilter.cos5_32;
        pp12 = (p4 - p13) * SynthesisFilter.cos7_32;
        pp13 = (p5 - p12) * SynthesisFilter.cos9_32;
        pp14 = (p6 - p11) * SynthesisFilter.cos11_32;
        pp15 = (p7 - p10) * SynthesisFilter.cos13_32;
        pp16 = (p8 - p9) * SynthesisFilter.cos15_32;
        p0 = pp0 + pp8;
        p2 = pp2 + pp7;
        p3 = pp3 + pp6;
        p4 = pp4 + pp5;
        p5 = (pp0 - pp8) * SynthesisFilter.cos1_16;
        p6 = (pp2 - pp7) * SynthesisFilter.cos3_16;
        p7 = (pp3 - pp6) * SynthesisFilter.cos5_16;
        p8 = (pp4 - pp5) * SynthesisFilter.cos7_16;
        p9 = pp9 + pp16;
        p10 = pp10 + pp15;
        p11 = pp11 + pp14;
        p12 = pp12 + pp13;
        p13 = (pp9 - pp16) * SynthesisFilter.cos1_16;
        p14 = (pp10 - pp15) * SynthesisFilter.cos3_16;
        p15 = (pp11 - pp14) * SynthesisFilter.cos5_16;
        p16 = (pp12 - pp13) * SynthesisFilter.cos7_16;
        pp0 = p0 + p4;
        pp2 = p2 + p3;
        pp3 = (p0 - p4) * SynthesisFilter.cos1_8;
        pp4 = (p2 - p3) * SynthesisFilter.cos3_8;
        pp5 = p5 + p8;
        pp6 = p6 + p7;
        pp7 = (p5 - p8) * SynthesisFilter.cos1_8;
        pp8 = (p6 - p7) * SynthesisFilter.cos3_8;
        pp9 = p9 + p12;
        pp10 = p10 + p11;
        pp11 = (p9 - p12) * SynthesisFilter.cos1_8;
        pp12 = (p10 - p11) * SynthesisFilter.cos3_8;
        pp13 = p13 + p16;
        pp14 = p14 + p15;
        pp15 = (p13 - p16) * SynthesisFilter.cos1_8;
        pp16 = (p14 - p15) * SynthesisFilter.cos3_8;
        p0 = pp0 + pp2;
        p2 = (pp0 - pp2) * SynthesisFilter.cos1_4;
        p3 = pp3 + pp4;
        p4 = (pp3 - pp4) * SynthesisFilter.cos1_4;
        p5 = pp5 + pp6;
        p6 = (pp5 - pp6) * SynthesisFilter.cos1_4;
        p7 = pp7 + pp8;
        p8 = (pp7 - pp8) * SynthesisFilter.cos1_4;
        p9 = pp9 + pp10;
        p10 = (pp9 - pp10) * SynthesisFilter.cos1_4;
        p11 = pp11 + pp12;
        p12 = (pp11 - pp12) * SynthesisFilter.cos1_4;
        p13 = pp13 + pp14;
        p14 = (pp13 - pp14) * SynthesisFilter.cos1_4;
        p15 = pp15 + pp16;
        p16 = (pp15 - pp16) * SynthesisFilter.cos1_4;
        final float new_v38;
        final float new_v37;
        final float new_v36;
        final float new_v35 = (new_v36 = (new_v37 = (new_v38 = p16) + p8) + p12) + p6 + p14;
        final float new_v40;
        final float new_v39 = (new_v40 = p16 + p12 + p4) + p14;
        final float new_v42;
        final float new_v41 = -(new_v42 = (tmp1 = p14 + p16 + p10) + p2) - p15;
        final float new_v44;
        final float new_v43 = -(new_v44 = tmp1 + p6 + p8) - p7 - p15;
        final float new_v45 = (tmp1 = -p11 - p12 - p15 - p16) - p14 - p3 - p4;
        final float new_v46 = tmp1 - p14 - p6 - p7 - p8;
        final float new_v47 = tmp1 - p13 - p3 - p4;
        final float tmp2;
        final float new_v48 = tmp1 - p13 - (tmp2 = p5 + p7 + p8);
        final float new_v49 = (tmp1 = -p9 - p13 - p15 - p16) - p0;
        final float new_v50 = tmp1 - tmp2;
        float[] dest = this.actual_v;
        final int pos = this.actual_write_pos;
        dest[0 + pos] = new_v32;
        dest[16 + pos] = new_v42;
        dest[32 + pos] = new_v27;
        dest[48 + pos] = new_v44;
        dest[64 + pos] = new_v20;
        dest[80 + pos] = new_v35;
        dest[96 + pos] = new_v23;
        dest[112 + pos] = new_v39;
        dest[128 + pos] = new_v34;
        dest[144 + pos] = new_v40;
        dest[160 + pos] = new_v24;
        dest[176 + pos] = new_v36;
        dest[192 + pos] = new_v21;
        dest[208 + pos] = new_v37;
        dest[224 + pos] = new_v25;
        dest[240 + pos] = new_v38;
        dest[256 + pos] = 0.0f;
        dest[272 + pos] = -new_v38;
        dest[288 + pos] = -new_v25;
        dest[304 + pos] = -new_v37;
        dest[320 + pos] = -new_v21;
        dest[336 + pos] = -new_v36;
        dest[352 + pos] = -new_v24;
        dest[368 + pos] = -new_v40;
        dest[384 + pos] = -new_v34;
        dest[400 + pos] = -new_v39;
        dest[416 + pos] = -new_v23;
        dest[432 + pos] = -new_v35;
        dest[448 + pos] = -new_v20;
        dest[464 + pos] = -new_v44;
        dest[480 + pos] = -new_v27;
        dest[496 + pos] = -new_v42;
        dest = ((this.actual_v == this.v1) ? this.v2 : this.v1);
        dest[0 + pos] = -new_v32;
        dest[16 + pos] = new_v41;
        dest[32 + pos] = new_v26;
        dest[48 + pos] = new_v43;
        dest[64 + pos] = new_v19;
        dest[80 + pos] = new_v46;
        dest[96 + pos] = new_v28;
        dest[112 + pos] = new_v45;
        dest[128 + pos] = new_v33;
        dest[144 + pos] = new_v47;
        dest[160 + pos] = new_v30;
        dest[176 + pos] = new_v48;
        dest[192 + pos] = new_v22;
        dest[208 + pos] = new_v50;
        dest[224 + pos] = new_v29;
        dest[240 + pos] = new_v49;
        dest[256 + pos] = new_v31;
        dest[272 + pos] = new_v49;
        dest[288 + pos] = new_v29;
        dest[304 + pos] = new_v50;
        dest[320 + pos] = new_v22;
        dest[336 + pos] = new_v48;
        dest[352 + pos] = new_v30;
        dest[368 + pos] = new_v47;
        dest[384 + pos] = new_v33;
        dest[400 + pos] = new_v45;
        dest[416 + pos] = new_v28;
        dest[432 + pos] = new_v46;
        dest[448 + pos] = new_v19;
        dest[464 + pos] = new_v43;
        dest[480 + pos] = new_v26;
        dest[496 + pos] = new_v41;
    }
    
    private void compute_pcm_samples0(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[0 + dvp] * dp[0] + vp[15 + dvp] * dp[1] + vp[14 + dvp] * dp[2] + vp[13 + dvp] * dp[3] + vp[12 + dvp] * dp[4] + vp[11 + dvp] * dp[5] + vp[10 + dvp] * dp[6] + vp[9 + dvp] * dp[7] + vp[8 + dvp] * dp[8] + vp[7 + dvp] * dp[9] + vp[6 + dvp] * dp[10] + vp[5 + dvp] * dp[11] + vp[4 + dvp] * dp[12] + vp[3 + dvp] * dp[13] + vp[2 + dvp] * dp[14] + vp[1 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples1(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[1 + dvp] * dp[0] + vp[0 + dvp] * dp[1] + vp[15 + dvp] * dp[2] + vp[14 + dvp] * dp[3] + vp[13 + dvp] * dp[4] + vp[12 + dvp] * dp[5] + vp[11 + dvp] * dp[6] + vp[10 + dvp] * dp[7] + vp[9 + dvp] * dp[8] + vp[8 + dvp] * dp[9] + vp[7 + dvp] * dp[10] + vp[6 + dvp] * dp[11] + vp[5 + dvp] * dp[12] + vp[4 + dvp] * dp[13] + vp[3 + dvp] * dp[14] + vp[2 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples2(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[2 + dvp] * dp[0] + vp[1 + dvp] * dp[1] + vp[0 + dvp] * dp[2] + vp[15 + dvp] * dp[3] + vp[14 + dvp] * dp[4] + vp[13 + dvp] * dp[5] + vp[12 + dvp] * dp[6] + vp[11 + dvp] * dp[7] + vp[10 + dvp] * dp[8] + vp[9 + dvp] * dp[9] + vp[8 + dvp] * dp[10] + vp[7 + dvp] * dp[11] + vp[6 + dvp] * dp[12] + vp[5 + dvp] * dp[13] + vp[4 + dvp] * dp[14] + vp[3 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples3(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[3 + dvp] * dp[0] + vp[2 + dvp] * dp[1] + vp[1 + dvp] * dp[2] + vp[0 + dvp] * dp[3] + vp[15 + dvp] * dp[4] + vp[14 + dvp] * dp[5] + vp[13 + dvp] * dp[6] + vp[12 + dvp] * dp[7] + vp[11 + dvp] * dp[8] + vp[10 + dvp] * dp[9] + vp[9 + dvp] * dp[10] + vp[8 + dvp] * dp[11] + vp[7 + dvp] * dp[12] + vp[6 + dvp] * dp[13] + vp[5 + dvp] * dp[14] + vp[4 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples4(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[4 + dvp] * dp[0] + vp[3 + dvp] * dp[1] + vp[2 + dvp] * dp[2] + vp[1 + dvp] * dp[3] + vp[0 + dvp] * dp[4] + vp[15 + dvp] * dp[5] + vp[14 + dvp] * dp[6] + vp[13 + dvp] * dp[7] + vp[12 + dvp] * dp[8] + vp[11 + dvp] * dp[9] + vp[10 + dvp] * dp[10] + vp[9 + dvp] * dp[11] + vp[8 + dvp] * dp[12] + vp[7 + dvp] * dp[13] + vp[6 + dvp] * dp[14] + vp[5 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples5(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[5 + dvp] * dp[0] + vp[4 + dvp] * dp[1] + vp[3 + dvp] * dp[2] + vp[2 + dvp] * dp[3] + vp[1 + dvp] * dp[4] + vp[0 + dvp] * dp[5] + vp[15 + dvp] * dp[6] + vp[14 + dvp] * dp[7] + vp[13 + dvp] * dp[8] + vp[12 + dvp] * dp[9] + vp[11 + dvp] * dp[10] + vp[10 + dvp] * dp[11] + vp[9 + dvp] * dp[12] + vp[8 + dvp] * dp[13] + vp[7 + dvp] * dp[14] + vp[6 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples6(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[6 + dvp] * dp[0] + vp[5 + dvp] * dp[1] + vp[4 + dvp] * dp[2] + vp[3 + dvp] * dp[3] + vp[2 + dvp] * dp[4] + vp[1 + dvp] * dp[5] + vp[0 + dvp] * dp[6] + vp[15 + dvp] * dp[7] + vp[14 + dvp] * dp[8] + vp[13 + dvp] * dp[9] + vp[12 + dvp] * dp[10] + vp[11 + dvp] * dp[11] + vp[10 + dvp] * dp[12] + vp[9 + dvp] * dp[13] + vp[8 + dvp] * dp[14] + vp[7 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples7(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[7 + dvp] * dp[0] + vp[6 + dvp] * dp[1] + vp[5 + dvp] * dp[2] + vp[4 + dvp] * dp[3] + vp[3 + dvp] * dp[4] + vp[2 + dvp] * dp[5] + vp[1 + dvp] * dp[6] + vp[0 + dvp] * dp[7] + vp[15 + dvp] * dp[8] + vp[14 + dvp] * dp[9] + vp[13 + dvp] * dp[10] + vp[12 + dvp] * dp[11] + vp[11 + dvp] * dp[12] + vp[10 + dvp] * dp[13] + vp[9 + dvp] * dp[14] + vp[8 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples8(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[8 + dvp] * dp[0] + vp[7 + dvp] * dp[1] + vp[6 + dvp] * dp[2] + vp[5 + dvp] * dp[3] + vp[4 + dvp] * dp[4] + vp[3 + dvp] * dp[5] + vp[2 + dvp] * dp[6] + vp[1 + dvp] * dp[7] + vp[0 + dvp] * dp[8] + vp[15 + dvp] * dp[9] + vp[14 + dvp] * dp[10] + vp[13 + dvp] * dp[11] + vp[12 + dvp] * dp[12] + vp[11 + dvp] * dp[13] + vp[10 + dvp] * dp[14] + vp[9 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples9(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[9 + dvp] * dp[0] + vp[8 + dvp] * dp[1] + vp[7 + dvp] * dp[2] + vp[6 + dvp] * dp[3] + vp[5 + dvp] * dp[4] + vp[4 + dvp] * dp[5] + vp[3 + dvp] * dp[6] + vp[2 + dvp] * dp[7] + vp[1 + dvp] * dp[8] + vp[0 + dvp] * dp[9] + vp[15 + dvp] * dp[10] + vp[14 + dvp] * dp[11] + vp[13 + dvp] * dp[12] + vp[12 + dvp] * dp[13] + vp[11 + dvp] * dp[14] + vp[10 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples10(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[10 + dvp] * dp[0] + vp[9 + dvp] * dp[1] + vp[8 + dvp] * dp[2] + vp[7 + dvp] * dp[3] + vp[6 + dvp] * dp[4] + vp[5 + dvp] * dp[5] + vp[4 + dvp] * dp[6] + vp[3 + dvp] * dp[7] + vp[2 + dvp] * dp[8] + vp[1 + dvp] * dp[9] + vp[0 + dvp] * dp[10] + vp[15 + dvp] * dp[11] + vp[14 + dvp] * dp[12] + vp[13 + dvp] * dp[13] + vp[12 + dvp] * dp[14] + vp[11 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples11(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[11 + dvp] * dp[0] + vp[10 + dvp] * dp[1] + vp[9 + dvp] * dp[2] + vp[8 + dvp] * dp[3] + vp[7 + dvp] * dp[4] + vp[6 + dvp] * dp[5] + vp[5 + dvp] * dp[6] + vp[4 + dvp] * dp[7] + vp[3 + dvp] * dp[8] + vp[2 + dvp] * dp[9] + vp[1 + dvp] * dp[10] + vp[0 + dvp] * dp[11] + vp[15 + dvp] * dp[12] + vp[14 + dvp] * dp[13] + vp[13 + dvp] * dp[14] + vp[12 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples12(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[12 + dvp] * dp[0] + vp[11 + dvp] * dp[1] + vp[10 + dvp] * dp[2] + vp[9 + dvp] * dp[3] + vp[8 + dvp] * dp[4] + vp[7 + dvp] * dp[5] + vp[6 + dvp] * dp[6] + vp[5 + dvp] * dp[7] + vp[4 + dvp] * dp[8] + vp[3 + dvp] * dp[9] + vp[2 + dvp] * dp[10] + vp[1 + dvp] * dp[11] + vp[0 + dvp] * dp[12] + vp[15 + dvp] * dp[13] + vp[14 + dvp] * dp[14] + vp[13 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples13(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[13 + dvp] * dp[0] + vp[12 + dvp] * dp[1] + vp[11 + dvp] * dp[2] + vp[10 + dvp] * dp[3] + vp[9 + dvp] * dp[4] + vp[8 + dvp] * dp[5] + vp[7 + dvp] * dp[6] + vp[6 + dvp] * dp[7] + vp[5 + dvp] * dp[8] + vp[4 + dvp] * dp[9] + vp[3 + dvp] * dp[10] + vp[2 + dvp] * dp[11] + vp[1 + dvp] * dp[12] + vp[0 + dvp] * dp[13] + vp[15 + dvp] * dp[14] + vp[14 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples14(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[14 + dvp] * dp[0] + vp[13 + dvp] * dp[1] + vp[12 + dvp] * dp[2] + vp[11 + dvp] * dp[3] + vp[10 + dvp] * dp[4] + vp[9 + dvp] * dp[5] + vp[8 + dvp] * dp[6] + vp[7 + dvp] * dp[7] + vp[6 + dvp] * dp[8] + vp[5 + dvp] * dp[9] + vp[4 + dvp] * dp[10] + vp[3 + dvp] * dp[11] + vp[2 + dvp] * dp[12] + vp[1 + dvp] * dp[13] + vp[0 + dvp] * dp[14] + vp[15 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples15(final OutputBuffer buffer) {
        final float[] vp = this.actual_v;
        final float[] tmpOut = this._tmpOut;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            final float[] dp = SynthesisFilter.d16[i];
            final float pcm_sample = (vp[15 + dvp] * dp[0] + vp[14 + dvp] * dp[1] + vp[13 + dvp] * dp[2] + vp[12 + dvp] * dp[3] + vp[11 + dvp] * dp[4] + vp[10 + dvp] * dp[5] + vp[9 + dvp] * dp[6] + vp[8 + dvp] * dp[7] + vp[7 + dvp] * dp[8] + vp[6 + dvp] * dp[9] + vp[5 + dvp] * dp[10] + vp[4 + dvp] * dp[11] + vp[3 + dvp] * dp[12] + vp[2 + dvp] * dp[13] + vp[1 + dvp] * dp[14] + vp[0 + dvp] * dp[15]) * this.scalefactor;
            tmpOut[i] = pcm_sample;
            dvp += 16;
        }
    }
    
    private void compute_pcm_samples(final OutputBuffer buffer) {
        switch (this.actual_write_pos) {
            case 0: {
                this.compute_pcm_samples0(buffer);
                break;
            }
            case 1: {
                this.compute_pcm_samples1(buffer);
                break;
            }
            case 2: {
                this.compute_pcm_samples2(buffer);
                break;
            }
            case 3: {
                this.compute_pcm_samples3(buffer);
                break;
            }
            case 4: {
                this.compute_pcm_samples4(buffer);
                break;
            }
            case 5: {
                this.compute_pcm_samples5(buffer);
                break;
            }
            case 6: {
                this.compute_pcm_samples6(buffer);
                break;
            }
            case 7: {
                this.compute_pcm_samples7(buffer);
                break;
            }
            case 8: {
                this.compute_pcm_samples8(buffer);
                break;
            }
            case 9: {
                this.compute_pcm_samples9(buffer);
                break;
            }
            case 10: {
                this.compute_pcm_samples10(buffer);
                break;
            }
            case 11: {
                this.compute_pcm_samples11(buffer);
                break;
            }
            case 12: {
                this.compute_pcm_samples12(buffer);
                break;
            }
            case 13: {
                this.compute_pcm_samples13(buffer);
                break;
            }
            case 14: {
                this.compute_pcm_samples14(buffer);
                break;
            }
            case 15: {
                this.compute_pcm_samples15(buffer);
                break;
            }
        }
        if (buffer != null) {
            buffer.appendSamples(this.channel, this._tmpOut);
        }
    }
    
    public void calculate_pcm_samples(final OutputBuffer buffer) {
        this.compute_new_v();
        this.compute_pcm_samples(buffer);
        this.actual_write_pos = (this.actual_write_pos + 1 & 0xF);
        this.actual_v = ((this.actual_v == this.v1) ? this.v2 : this.v1);
        for (int p = 0; p < 32; ++p) {
            this.samples[p] = 0.0f;
        }
    }
    
    private static float[] load_d() {
        try {
            final Class elemType = Float.TYPE;
            final Object o = deserializeArray(SynthesisFilter.class.getResourceAsStream("/sfd.ser"), elemType, 512);
            return (float[])o;
        }
        catch (IOException ex) {
            throw new ExceptionInInitializerError(ex);
        }
    }
    
    private static Object deserializeArray(final InputStream in, final Class elemType, final int length) throws IOException {
        if (elemType == null) {
            throw new NullPointerException("elemType");
        }
        if (length < -1) {
            throw new IllegalArgumentException("length");
        }
        final Object obj = deserialize(in);
        final Class cls = obj.getClass();
        if (!cls.isArray()) {
            throw new InvalidObjectException("object is not an array");
        }
        final Class arrayElemType = cls.getComponentType();
        if (arrayElemType != elemType) {
            throw new InvalidObjectException("unexpected array component type");
        }
        if (length != -1) {
            final int arrayLength = Array.getLength(obj);
            if (arrayLength != length) {
                throw new InvalidObjectException("array length mismatch");
            }
        }
        return obj;
    }
    
    public static Object deserialize(final InputStream in) throws IOException {
        if (in == null) {
            throw new NullPointerException("in");
        }
        final ObjectInputStream objIn = new ObjectInputStream(in);
        Object obj;
        try {
            obj = objIn.readObject();
        }
        catch (ClassNotFoundException ex) {
            throw new InvalidClassException(ex.toString());
        }
        return obj;
    }
    
    private static float[][] splitArray(final float[] array, final int blockSize) {
        final int size = array.length / blockSize;
        final float[][] split = new float[size][];
        for (int i = 0; i < size; ++i) {
            split[i] = subArray(array, i * blockSize, blockSize);
        }
        return split;
    }
    
    private static float[] subArray(final float[] array, final int offs, int len) {
        if (offs + len > array.length) {
            len = array.length - offs;
        }
        if (len < 0) {
            len = 0;
        }
        final float[] subarray = new float[len];
        for (int i = 0; i < len; ++i) {
            subarray[i] = array[offs + i];
        }
        return subarray;
    }
    
    static {
        cos1_64 = (float)(1.0 / (2.0 * Math.cos(0.04908738521234052)));
        cos3_64 = (float)(1.0 / (2.0 * Math.cos(0.14726215563702155)));
        cos5_64 = (float)(1.0 / (2.0 * Math.cos(0.2454369260617026)));
        cos7_64 = (float)(1.0 / (2.0 * Math.cos(0.3436116964863836)));
        cos9_64 = (float)(1.0 / (2.0 * Math.cos(0.44178646691106466)));
        cos11_64 = (float)(1.0 / (2.0 * Math.cos(0.5399612373357456)));
        cos13_64 = (float)(1.0 / (2.0 * Math.cos(0.6381360077604268)));
        cos15_64 = (float)(1.0 / (2.0 * Math.cos(0.7363107781851077)));
        cos17_64 = (float)(1.0 / (2.0 * Math.cos(0.8344855486097889)));
        cos19_64 = (float)(1.0 / (2.0 * Math.cos(0.9326603190344698)));
        cos21_64 = (float)(1.0 / (2.0 * Math.cos(1.030835089459151)));
        cos23_64 = (float)(1.0 / (2.0 * Math.cos(1.1290098598838318)));
        cos25_64 = (float)(1.0 / (2.0 * Math.cos(1.227184630308513)));
        cos27_64 = (float)(1.0 / (2.0 * Math.cos(1.325359400733194)));
        cos29_64 = (float)(1.0 / (2.0 * Math.cos(1.423534171157875)));
        cos31_64 = (float)(1.0 / (2.0 * Math.cos(1.521708941582556)));
        cos1_32 = (float)(1.0 / (2.0 * Math.cos(0.09817477042468103)));
        cos3_32 = (float)(1.0 / (2.0 * Math.cos(0.2945243112740431)));
        cos5_32 = (float)(1.0 / (2.0 * Math.cos(0.4908738521234052)));
        cos7_32 = (float)(1.0 / (2.0 * Math.cos(0.6872233929727672)));
        cos9_32 = (float)(1.0 / (2.0 * Math.cos(0.8835729338221293)));
        cos11_32 = (float)(1.0 / (2.0 * Math.cos(1.0799224746714913)));
        cos13_32 = (float)(1.0 / (2.0 * Math.cos(1.2762720155208536)));
        cos15_32 = (float)(1.0 / (2.0 * Math.cos(1.4726215563702154)));
        cos1_16 = (float)(1.0 / (2.0 * Math.cos(0.19634954084936207)));
        cos3_16 = (float)(1.0 / (2.0 * Math.cos(0.5890486225480862)));
        cos5_16 = (float)(1.0 / (2.0 * Math.cos(0.9817477042468103)));
        cos7_16 = (float)(1.0 / (2.0 * Math.cos(1.3744467859455345)));
        cos1_8 = (float)(1.0 / (2.0 * Math.cos(0.39269908169872414)));
        cos3_8 = (float)(1.0 / (2.0 * Math.cos(1.1780972450961724)));
        cos1_4 = (float)(1.0 / (2.0 * Math.cos(0.7853981633974483)));
        SynthesisFilter.d = null;
        SynthesisFilter.d16 = null;
    }
}
