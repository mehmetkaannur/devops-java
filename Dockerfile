FROM openjdk:17-slim

RUN apt-get update

# Install Maven
RUN apt-get install maven -y

RUN apt-get install pandoc -y
RUN apt-get install pdflatex -y
RUN apk add texlive-latex-base texlive-fonts-recommended texlive-latex-extra -y
RUN mkdir -p /simplewebapp
COPY ./src /simplewebapp
WORKDIR /simplewebapp
RUN mvn package
RUN sh /target/bin/simplewebapp
