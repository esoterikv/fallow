## fallow

An experimental messaging framework, designed for elegant and efficient communication.

### Why Fallow?

- **Flexible**: Supports Redis and NATS out of the box.
- **Agnostic**: Use JSON, MsgPack, or plug in your own.
- **Built on [Wisp](https://github.com/vanqure/wisp)**: Minimal, high-performance event bus powering Fallow’s internals.
- **Simple & Expressive**: Clean annotations and subscribers, no boilerplate.

### Modules

A project depends on `fallow-codec-common` plus one codec implementation (e.g. `fallow-codec-jackson`, or your own), and on `fallow-broker-common` plus one broker implementation (`fallow-broker-nats` or `fallow-broker-redis`) — not both brokers at once. The `fallow-demo` modules are a runnable example, not something to depend on.

- **fallow-codec-common**: Defines the `Packet` base type and the `PacketCodec` interface for serializing/deserializing packets.
- **fallow-codec-jackson**: `PacketCodec` implementation backed by Jackson's `ObjectMapper`.
- **fallow-broker-common**: Defines the `PacketBroker` interface (publish, request/response, subscribe) and its exceptions.
- **fallow-broker-nats**: `PacketBroker` implementation over a NATS connection, built on the Wisp event bus.
- **fallow-broker-redis**: `PacketBroker` implementation over Redis pub/sub (via Lettuce), built on the Wisp event bus.
- **fallow-demo:fallow-demo-shared**: Shared demo packet types (broadcast and master/slave request/response) and their subscribers.
- **fallow-demo:fallow-demo-server**: Demo server that subscribes to broadcast/request topics over Redis and publishes a broadcast message.
- **fallow-demo:fallow-demo-client**: Demo client that sends a request to the demo server and publishes a broadcast message over Redis.

### Get started

You can build dependency and append it to your local .m2 directory, by using: `./gradlew publishToMavenLocal`

### Using Fallow

Fallow in action:
[Checkout demo](/fallow-demo)

---

![Visitor Count](https://visitor-badge.laobi.icu/badge?page_id=vanqure.fallow)
