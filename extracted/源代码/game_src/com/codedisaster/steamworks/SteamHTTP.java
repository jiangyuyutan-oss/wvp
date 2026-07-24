// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

import java.nio.ByteBuffer;

public class SteamHTTP extends SteamInterface
{
    public SteamHTTP(final SteamHTTPCallback callback) {
        this(SteamAPI.getSteamHTTPPointer(), createCallback(new SteamHTTPCallbackAdapter(callback)));
    }
    
    SteamHTTP(final long pointer, final long callback) {
        super(pointer, callback);
    }
    
    public SteamHTTPRequestHandle createHTTPRequest(final HTTPMethod requestMethod, final String absoluteURL) {
        return new SteamHTTPRequestHandle(createHTTPRequest(this.pointer, requestMethod.ordinal(), absoluteURL));
    }
    
    public boolean setHTTPRequestContextValue(final SteamHTTPRequestHandle request, final long contextValue) {
        return setHTTPRequestContextValue(this.pointer, request.handle, contextValue);
    }
    
    public boolean setHTTPRequestNetworkActivityTimeout(final SteamHTTPRequestHandle request, final int timeoutSeconds) {
        return setHTTPRequestNetworkActivityTimeout(this.pointer, request.handle, timeoutSeconds);
    }
    
    public boolean setHTTPRequestHeaderValue(final SteamHTTPRequestHandle request, final String headerName, final String headerValue) {
        return setHTTPRequestHeaderValue(this.pointer, request.handle, headerName, headerValue);
    }
    
    public boolean setHTTPRequestGetOrPostParameter(final SteamHTTPRequestHandle request, final String paramName, final String paramValue) {
        return setHTTPRequestGetOrPostParameter(this.pointer, request.handle, paramName, paramValue);
    }
    
    public SteamAPICall sendHTTPRequest(final SteamHTTPRequestHandle request) {
        return new SteamAPICall(sendHTTPRequest(this.pointer, this.callback, request.handle));
    }
    
    public SteamAPICall sendHTTPRequestAndStreamResponse(final SteamHTTPRequestHandle request) {
        return new SteamAPICall(sendHTTPRequestAndStreamResponse(this.pointer, request.handle));
    }
    
    public int getHTTPResponseHeaderSize(final SteamHTTPRequestHandle request, final String headerName) {
        return getHTTPResponseHeaderSize(this.pointer, request.handle, headerName);
    }
    
    public boolean getHTTPResponseHeaderValue(final SteamHTTPRequestHandle request, final String headerName, final ByteBuffer value) throws SteamException {
        if (!value.isDirect()) {
            throw new SteamException("Direct buffer required!");
        }
        return getHTTPResponseHeaderValue(this.pointer, request.handle, headerName, value, value.position(), value.remaining());
    }
    
    public int getHTTPResponseBodySize(final SteamHTTPRequestHandle request) {
        return getHTTPResponseBodySize(this.pointer, request.handle);
    }
    
    public boolean getHTTPResponseBodyData(final SteamHTTPRequestHandle request, final ByteBuffer data) throws SteamException {
        if (!data.isDirect()) {
            throw new SteamException("Direct buffer required!");
        }
        return getHTTPResponseBodyData(this.pointer, request.handle, data, data.position(), data.remaining());
    }
    
    public boolean getHTTPStreamingResponseBodyData(final SteamHTTPRequestHandle request, final int bodyDataOffset, final ByteBuffer data) throws SteamException {
        if (!data.isDirect()) {
            throw new SteamException("Direct buffer required!");
        }
        return getHTTPStreamingResponseBodyData(this.pointer, request.handle, bodyDataOffset, data, data.position(), data.remaining());
    }
    
    public boolean releaseHTTPRequest(final SteamHTTPRequestHandle request) {
        return releaseHTTPRequest(this.pointer, request.handle);
    }
    
    private static native long createCallback(final SteamHTTPCallbackAdapter p0);
    
    private static native long createHTTPRequest(final long p0, final int p1, final String p2);
    
    private static native boolean setHTTPRequestContextValue(final long p0, final long p1, final long p2);
    
    private static native boolean setHTTPRequestNetworkActivityTimeout(final long p0, final long p1, final int p2);
    
    private static native boolean setHTTPRequestHeaderValue(final long p0, final long p1, final String p2, final String p3);
    
    private static native boolean setHTTPRequestGetOrPostParameter(final long p0, final long p1, final String p2, final String p3);
    
    private static native long sendHTTPRequest(final long p0, final long p1, final long p2);
    
    private static native long sendHTTPRequestAndStreamResponse(final long p0, final long p1);
    
    private static native int getHTTPResponseHeaderSize(final long p0, final long p1, final String p2);
    
    private static native boolean getHTTPResponseHeaderValue(final long p0, final long p1, final String p2, final ByteBuffer p3, final int p4, final int p5);
    
    private static native int getHTTPResponseBodySize(final long p0, final long p1);
    
    private static native boolean getHTTPResponseBodyData(final long p0, final long p1, final ByteBuffer p2, final int p3, final int p4);
    
    private static native boolean getHTTPStreamingResponseBodyData(final long p0, final long p1, final int p2, final ByteBuffer p3, final int p4, final int p5);
    
    private static native boolean releaseHTTPRequest(final long p0, final long p1);
    
    public enum HTTPMethod
    {
        Invalid, 
        GET, 
        HEAD, 
        POST, 
        PUT, 
        DELETE, 
        OPTIONS;
    }
    
    public enum HTTPStatusCode
    {
        Invalid(0), 
        Continue(100), 
        SwitchingProtocols(101), 
        OK(200), 
        Created(201), 
        Accepted(202), 
        NonAuthoritative(203), 
        NoContent(204), 
        ResetContent(205), 
        PartialContent(206), 
        MultipleChoices(300), 
        MovedPermanently(301), 
        Found(302), 
        SeeOther(303), 
        NotModified(304), 
        UseProxy(305), 
        TemporaryRedirect(307), 
        BadRequest(400), 
        Unauthorized(401), 
        PaymentRequired(402), 
        Forbidden(403), 
        NotFound(404), 
        MethodNotAllowed(405), 
        NotAcceptable(406), 
        ProxyAuthRequired(407), 
        RequestTimeout(408), 
        Conflict(409), 
        Gone(410), 
        LengthRequired(411), 
        PreconditionFailed(412), 
        RequestEntityTooLarge(413), 
        RequestURITooLong(414), 
        UnsupportedMediaType(415), 
        RequestedRangeNotSatisfiable(416), 
        ExpectationFailed(417), 
        Unknown4xx(418), 
        TooManyRequests(429), 
        InternalServerError(500), 
        NotImplemented(501), 
        BadGateway(502), 
        ServiceUnavailable(503), 
        GatewayTimeout(504), 
        HTTPVersionNotSupported(505), 
        Unknown5xx(599);
        
        private final int code;
        private static final HTTPStatusCode[] values;
        
        private HTTPStatusCode(final int code) {
            this.code = code;
        }
        
        static HTTPStatusCode byValue(final int statusCode) {
            for (final HTTPStatusCode value : HTTPStatusCode.values) {
                if (value.code == statusCode) {
                    return value;
                }
            }
            return HTTPStatusCode.Invalid;
        }
        
        static {
            values = values();
        }
    }
}
