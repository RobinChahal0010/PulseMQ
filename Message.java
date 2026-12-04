
class Message {

    private final String topic;
    private final String content;
    private final long timestamp;
    private final long offset;
    private final String producerId;

    public Message(long offset, String topic, String content, String producerId) {

        this.offset = offset;
        this.topic = topic;
        this.content = content;
        this.producerId = producerId;
        this.timestamp = System.currentTimeMillis();
    }

    public long getOffset() {
        return offset;
    }

    public String getTopic() {
        return topic;
    }

    public String getContent() {
        return content;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getProducerId() {
        return producerId;
    }

    @Override
    public String toString() {
        return String.format(
            "[Offset=%d] [Topic=%s] [Producer=%s] %s | %d",
            offset,
            topic,
            producerId,
            content,
            timestamp
        );
    }
}
