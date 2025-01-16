FROM maven:3.9.9-eclipse-temurin-11

RUN apt update && \
  apt install pandoc texlive-latex-base \
  texlive-fonts-recommended texlive-latex-extra -y
RUN mkdir -p /simplewebapp
COPY . /simplewebapp
WORKDIR /simplewebapp
RUN mvn package
ENV PORT=5000
CMD sh /simplewebapp/target/bin/simplewebapp
