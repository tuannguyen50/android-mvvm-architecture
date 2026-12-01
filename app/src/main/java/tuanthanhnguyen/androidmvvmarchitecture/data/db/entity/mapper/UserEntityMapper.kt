/*
 * Copyright (C) 2017 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

// Tuan Thanh Nguyen created this file.

package tuanthanhnguyen.androidmvvmarchitecture.data.db.entity.mapper

import tuanthanhnguyen.androidmvvmarchitecture.data.db.entity.UserEntity
import tuanthanhnguyen.androidmvvmarchitecture.data.model.UserDataModel

object UserEntityMapper {

    fun userDataModelToUserEntity(userDataModel: UserDataModel): UserEntity {
        return UserEntity(
            userDataModel.id,
            userDataModel.username,
            userDataModel.name,
            UserLinksEmbeddedMapper.userLinksDataModelToUserLinksEmbedded(
                userDataModel.userLinksDataModel
            )
        )
    }

    fun userEntityToUserDataModel(userEntity: UserEntity): UserDataModel {
        return UserDataModel(
            userEntity.id,
            userEntity.username,
            userEntity.name,
            UserLinksEmbeddedMapper.userLinksEmbeddedToUserLinksDataModel(
                userEntity.userLinksEmbedded
            )
        )
    }
}