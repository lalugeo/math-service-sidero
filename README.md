# math-service-sidero
This repository contains the code to generate a Fibonacci sequence. The sequence can be generated using multiple algorithms.
The algorithms that are implemented are:
 - Simple Recursive
 - Binets Formula

The architecture / code composition makes it easier to implement more algorithms. Which algorithm is used for the calculation
is controlled by the ``math_api.fibonacci.algorithm`` value in properties file.

## Building and Running
Tools required:
 - docker
```bash
docker build -t math-api:latest .
docker run -p 8080:8080 math-api:latest
```

## Testing
```bash
curl http://localhost:8080/api/v1/fibonacci_series?n=10

# start new and change the algorithm
docker run --rm -p 8080:8080 -e MATH_API_FIBONACCI_ALGORITHM=binets math-api:latest
```
