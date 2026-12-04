
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

class Broker {

    private final Map<String, BlockingQueue<Message>> topics =
            new ConcurrentHashMap<>();

    private final Map<String, AtomicLong> offsets =
            new ConcurrentHashMap<>();

    // CREATE TOPIC
    public void createTopic(String topicName) {

        if (topicName == null || topicName.isBlank()) {
            System.out.println("[ERROR] Invalid topic name.");
            return;
        }

        BlockingQueue<Message> existing =
                topics.putIfAbsent(topicName, new LinkedBlockingQueue<>());

        if (existing == null) {
            offsets.put(topicName, new AtomicLong(0));
            System.out.println("[TOPIC CREATED] " + topicName);
        } else {
            System.out.println("[TOPIC ALREADY EXISTS] " + topicName);
        }
    }

    // PUBLISH MESSAGE
    public void publish(String topic, String content, String producerId) {

        BlockingQueue<Message> queue = topics.get(topic);
        AtomicLong offsetCounter = offsets.get(topic);

        if (queue == null || offsetCounter == null) {
            System.out.println("[ERROR] Topic does not exist.");
            return;
        }

        long offset = offsetCounter.getAndIncrement();

        Message message = new Message(
                offset,
                topic,
                content,
                producerId
        );

        try {
            queue.put(message);
            System.out.println("[PUBLISHED] " + message);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("[ERROR] Publishing interrupted.");
        }
    }

    // GET QUEUE
    public BlockingQueue<Message> getTopicQueue(String topic) {
        return topics.get(topic);
    }
}
