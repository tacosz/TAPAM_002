package com.example.tapam_002.repositori

interface ContainerApp {
    val repositoryAuth: RepositoryAuth
    val repositoryProduk: RepositoryProduk
    val repositoryPengirim: RepositoryPengirim
    val repositoryPengiriman: RepositoryPengiriman
}

class ContainerAppImpl : ContainerApp {
    override val repositoryAuth: RepositoryAuth by lazy {
        NetworkRepositoryAuth()
    }

    override val repositoryProduk: RepositoryProduk by lazy {
        NetworkRepositoryProduk()
    }

    override val repositoryPengirim: RepositoryPengirim by lazy {
        NetworkRepositoryPengirim()
    }

    override val repositoryPengiriman: RepositoryPengiriman by lazy {
        NetworkRepositoryPengiriman()
    }
}