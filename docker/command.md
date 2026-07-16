- [Basic command with docker](#basic-command-with-docker)
  - [Docker Container Run](#docker-container-run)
  - [Docker pull](#docker-pull)
  - [Docker list container](#docker-list-container)
  - [Docker stop container](#docker-stop-container)

# Basic command with docker
## Docker Container Run
```bash
docker container run <image-name>
docker container run --name <container-name> <image-name>
```
## Docker pull
```bash
docker pull <image-name>
```

## Docker list container
<table>
    <tr>
        <th>Flag</th>
        <th>Meaning</th>
    </tr>
    <tr>
        <td>-a</td>
        <td>All containers including stopped or running containers (default: only running)</td>
    </tr>
    <tr>
        <td>-l</td>
        <td>Latest container</td>
    </tr>
    <tr>
        <td>-q</td>
        <td>Only container IDs</td>
    </tr>
</table>

```bash
docker ps [tag]
```
## Docker stop container
```python
docker stop <container_name_or_id>
```
