package com.nobu.hotel.dto;

public class ChatResponse {
    private String reply;
    private Meta meta;

    public ChatResponse() {}
    public ChatResponse(String reply, long latencyMs, String model) {
        this.reply = reply;
        this.meta = new Meta(latencyMs, model);
    }

    public String getReply() { return reply; }
    public void setReply(String reply) { this.reply = reply; }

    public Meta getMeta() { return meta; }
    public void setMeta(Meta meta) { this.meta = meta; }

    public static class Meta {
        private long latencyMs;
        private String model;

        public Meta() {}
        public Meta(long latencyMs, String model) {
            this.latencyMs = latencyMs;
            this.model = model;
        }

        public long getLatencyMs() { return latencyMs; }
        public void setLatencyMs(long latencyMs) { this.latencyMs = latencyMs; }

        public String getModel() { return model; }
        public void setModel(String model) { this.model = model; }
    }
}


