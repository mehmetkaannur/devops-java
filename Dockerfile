# Start with Maven and OpenJDK 11 base image
FROM maven:3.9.9-eclipse-temurin-11

# Installing necessary packages
RUN apt-get update && \
  apt-get install -y --no-install-recommends \
  pandoc \
  texlive-latex-base \
  texlive-fonts-recommended \
  texlive-latex-extra \
  lmodern \
  docker.io \
  curl \
  && rm -rf /var/lib/apt/lists/* \
  && curl -fsSL https://deb.nodesource.com/setup_18.x | bash - \
  && apt-get install -y nodejs \
  && npm install -g pm2

# Set up working directory and copy the application
RUN mkdir -p /simplewebapp
COPY . /simplewebapp

# Set working directory
WORKDIR /simplewebapp

RUN mvn package
ENV PORT=5000
CMD sh /simplewebapp/target/bin/simplewebapp
