FROM mcr.microsoft.com/devcontainers/java:1-21-bullseye

# Set environment variables
ENV DEBIAN_FRONTEND=noninteractive

# Install common dependencies in a single layer
RUN rm /etc/apt/sources.list.d/yarn.list && \
    apt-get update && apt-get install -y --no-install-recommends \
    curl \
    wget \
    nano \
    bash-completion \
    postgresql-client \
    httpie \
    vim &&\
    apt-get autoremove -y && apt-get clean -y \
    && rm -rf /var/lib/apt/lists/*

#    vim \
#    postgresql-client \
#    httpie \

# Install kubectl
RUN curl -LO "https://dl.k8s.io/release/$(curl -L -s https://dl.k8s.io/release/stable.txt)/bin/linux/amd64/kubectl" && \
    install -o root -g root -m 0755 kubectl /usr/local/bin/kubectl && \
    rm kubectl

# Install kind
RUN curl -Lo ./kind https://kind.sigs.k8s.io/dl/v0.20.0/kind-linux-amd64 && \
    chmod +x ./kind && \
    mv ./kind /usr/local/bin/kind

# Pre-configure shell
RUN echo 'export PS1="$ "' >> /home/vscode/.bashrc && \
    echo 'alias k="kubectl"' >> /home/vscode/.bashrc && \
    echo 'source /usr/share/bash-completion/bash_completion' >> /home/vscode/.bashrc

# Install helm
RUN curl -fsSL -o get_helm.sh https://raw.githubusercontent.com/helm/helm/main/scripts/get-helm-3 && \
    chmod 700 get_helm.sh && \
    ./get_helm.sh && \
    rm get_helm.sh
# Set up Maven cache directory
RUN mkdir -p /home/vscode/.m2 && \
    chown -R vscode:vscode /home/vscode/.m2 && \
    mkdir -p /home/vscode/.kube && \
    chown -R vscode:vscode /home/vscode/.kube

# Create non-root vscode user (as expected by VS Code dev containers)
# RUN useradd -m vscode \
#    && echo 'vscode ALL=(ALL) NOPASSWD:ALL' >> /etc/sudoers

USER vscode
WORKDIR /workspace

#CMD ["/bin/bash"]