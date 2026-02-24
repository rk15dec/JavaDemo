Rate Limiter
============================================
A rate limiter is a mechanism used in software systems to control how many requests a user, client, or service can make 
within a specific time period.
1. Protecting infrastructure [Protects servers from overload]
2. Preventing abuse & DDoS [Prevents abuse (spam, brute-force attacks)]
3. Ensuring fair usage
4. Maintaining system stability
5. Production-Grade Rate Limiting Architecture

Where it can be applied
==============================================
1. APIs (Most Common Use Case) (Prevent API abuse and backend servers)
2. Authentication & Login Systems (Brute-force attacks and Credential stuffing) (Only 5 failed login attempts per 15 minutes.)
3. Messaging & Chat Systems (Spam messages and Bot flooding)
4. E-commerce Systems (Checkout APIs and Flash Sale)
   

Algoriths:
-----------------------------------------------
1. Token Bucket
2. Leaky Bucket
3. Fixed Window
4. Sliding Window
5. Sliding Log


Token Bucket
-------------------------------------------
The token bucket algorithm allows a certain number of tokens to be generated at a fixed rate. Each request
consumes a token. If there are no tokens available, the request is denied. This algorithm is useful for
controlling the rate of requests while allowing bursts of traffic.

Leaky Bucket
-------------------------------------------
The leaky bucket algorithm is similar to the token bucket, but instead of generating tokens, it processes
requests at a fixed rate. If the bucket is full, incoming requests are discarded. This algorithm is useful
for smoothing out bursts of traffic and ensuring a steady flow of requests.

It is usually implemented with a first-in-first-out (FIFO) queue. The algorithm works as follows:
1. When a request arrives, the system checks if the queue is full. If it is not full, the request is added to the queue.
2. Otherwise, the request is dropped. 
3. Requests are pulled from the queue and processed at regular intervals.


Fixed Window
-------------------------------------------
The fixed window algorithm divides time into fixed intervals (windows) and counts the number of requests
made within each window. If the number of requests exceeds the limit for that window, subsequent requests
are denied until the next window starts. This algorithm is simple but can lead to uneven distribution of
requests.

Sliding Log
-------------------------------------------
The sliding log algorithm maintains a log of timestamps for each request. It counts the number of requests
made within a specified time frame by checking the timestamps in the log. This algorithm provides a more
accurate rate limit, as it considers the exact time of each request. However, it can consume more memory if
there are a large number of requests, as it needs to store the timestamps for each request.

Sliding Window
-------------------------------------------
The sliding window algorithm is an improvement over the fixed window algorithm. It maintains a sliding window
of time and counts the number of requests made within that window. This allows for a more accurate rate limit,
as it considers the time of each request rather than just the number of requests in a fixed interval.
It is a hybrid approach that combines the fixed window counter and sliding window log.

Exceeding the rate limit
==========================================
In case a request is rate limited, APIs return a HTTP response code 429 (too many requests) to the client.
Depending on the use cases, we may enqueue the rate-limited requests to be processed later. 
For example, if some orders are rate limited due to system overload, we may keep those orders to be processed later.


High-level architecture
==========================================
The basic idea of rate limiting algorithms is simple. At the high-level, we need a counter to keep track of how many 
requests are sent from the same user, IP address, etc. If the counter is larger than the limit, the request is disallowed.
Where shall we store counters? Using the database is not a good idea due to slowness of disk access. 
In-memory cache is chosen because it is fast and supports time-based expiration strategy. For instance, Redis [11] is a 
popular option to implement rate limiting. It is an in-memory store that offers two commands: INCR and EXPIRE.
INCR: It increases the stored counter by 1.
EXPIRE: It sets a timeout for the counter. If the timeout expires, the counter is automatically deleted.

The client sends a request to rate limiting middleware.
Rate limiting middleware fetches the counter from the corresponding bucket in Redis and checks if the limit is reached or not.
If the limit is reached, the request is rejected.
If the limit is not reached, the request is sent to API servers. Meanwhile, the system increments the counter and saves 
it back to Redis.

Where to put the rate limiter?
===============================================
Client-side implementation. Generally speaking, client is an unreliable place to enforce rate limiting because client 
requests can easily be forged by malicious actors. Moreover, we might not have control over the client implementation.

Server-side implementation. Figure1 shows a rate limiter that is placed on the server-side.

