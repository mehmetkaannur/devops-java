FROM openjdk:17-slim

RUN apt-get update

# Install Maven
RUN apt-get install maven -y

RUN apt-get install pandoc -y
RUN apt-get install texlive-latex-base texlive-fonts-recommended texlive-latex-extra -y
RUN mkdir -p /simplewebapp
COPY . /simplewebapp
WORKDIR /simplewebapp
RUN mvn package
RUN sh /simplewebapp/target/bin/simplewebapp
