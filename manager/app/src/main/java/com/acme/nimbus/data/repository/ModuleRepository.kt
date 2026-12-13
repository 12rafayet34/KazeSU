package com.acme.nimbus.data.repository

import com.acme.nimbus.data.model.Module
import com.acme.nimbus.data.model.ModuleUpdateInfo

interface ModuleRepository {
    suspend fun getModules(): Result<List<Module>>
    suspend fun checkUpdate(module: Module): Result<ModuleUpdateInfo>
}
